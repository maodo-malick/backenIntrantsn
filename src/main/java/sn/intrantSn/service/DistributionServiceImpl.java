package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.DemandeDistribution;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.entity.dto.DistributionResponseDto;
import sn.intrantSn.exception.*;
import sn.intrantSn.repository.*;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class DistributionServiceImpl implements DistributionService {
    private final OrangeSmsService orangeSmsService;
    private final DistributionRepository distributionRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final QuotaAllocationRepository quotaAllocationRepository;
    private final TypeIntrantRepository typeIntrantRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final StockService stockService;
    private final DistributionCacheService cacheService;
    private final RateLimiterService rateLimiterService;
    private final BaremeQuotaRepository baremeQuotaRepository;
    private final TwilioSmsService twilioSmsService;

    @Override
    public String initierDistribution(Distribution distribution) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        rateLimiterService.verifierLimite(email);
        Agriculteur agriculteur = agriculteurRepository.findById(distribution.getAgriculteur().getId())
                .orElseThrow(() -> new AgriculteurNotFound(
                        "Agriculteur introuvable (ID: " + distribution.getAgriculteur().getId() + ")"));

        if (agriculteur.getHangar() == null) {
            throw new HangarInexistantException(
                    "L'agriculteur (ID: " + agriculteur.getId() + ") n'est rattaché à aucun hangar.");
        }

        Long idHangar = agriculteur.getHangar().getId();

        if (!quotaAllocationRepository.existsByAgriculteurIdAndTypeIntrantIdAndActifTrue(
                agriculteur.getId(), distribution.getTypeIntrant().getId())) {
            throw new QuotaIntrouvableException("Aucun quota trouvé pour cet agriculteur et ce type d'intrant");
        }

        if (!stockService.verifierDisponibilite(distribution.getTypeIntrant().getId(), idHangar,
                distribution.getQuantiteDistribuee())) {
            throw new StockInsuffisantException("Stock insuffisant dans ce hangar.");
        }

        String code = genererCodeSMS();
        LocalDateTime expiration = LocalDateTime.now().plusMinutes(10);

        DemandeDistribution demande = new DemandeDistribution(
                agriculteur.getId(),
                distribution.getTypeIntrant().getId(),
                idHangar,
                distribution.getQuantiteDistribuee(),
                code,
                expiration,
                distribution.getUtilisateur().getId()
        );

        String reference = cacheService.creerDemande(demande);

      /*  orangeSmsService.envoyerSms(
                agriculteur.getTelephone(),
                "Votre code de confirmation IntrantSN : " + code
        );

       */
        twilioSmsService.envoyerSms(
                agriculteur.getTelephone(),
                "Votre code de confirmation IntrantSN : " + code
        );
        return reference;
    }

    @Override
    public Distribution confirmerDistribution(String reference, String codeSaisi) {

        DemandeDistribution demande = cacheService.recupererDemande(reference);

        if (demande == null) {
            throw new CodeExpireException("Référence invalide ou expirée.");
        }

        if (demande.expiration().isBefore(LocalDateTime.now())) {
            cacheService.supprimerDemande(reference);
            throw new CodeExpireException("Le code a expiré.");
        }

        if (!demande.code().equals(codeSaisi)) {
            throw new CodeInvalideException("Code incorrect.");
        }

        if (!stockService.verifierDisponibilite(demande.typeIntrantId(), demande.hangarId(), demande.quantite())) {
            throw new StockInsuffisantException("Stock insuffisant dans ce hangar.");
        }

        Distribution distribution = new Distribution();
        Agriculteur agriculteur =agriculteurRepository.findById(demande.agriculteurId()).orElseThrow();
        distribution.setAgriculteur(agriculteur);
        distribution.setTypeIntrant(typeIntrantRepository.findById(demande.typeIntrantId()).orElseThrow());
        distribution.setUtilisateur(utilisateurRepository.findById(demande.utilisateurId()).orElseThrow());
        distribution.setQuantiteDistribuee(demande.quantite());
        Long seq = distributionRepository.prochainNumeroSequence();
        String numeroBon = "BON-" + LocalDateTime.now().getYear() + "-" + String.format("%04d", seq);
        distribution.setDateDistribution(LocalDateTime.now());
        distribution.setNumeroBon(numeroBon);
        QuotaAllocation quota = quotaAllocationRepository
                .findByAgriculteurIdAndTypeIntrantIdAndActifTrue(demande.agriculteurId(), demande.typeIntrantId())
                .orElse(null);

// ... construction de l'objet distribution existante ...
        distribution.setQuotaAllocation(quota);
        Double montantAttendu = baremeQuotaRepository
                .findByTypeIntrantIdAndCulturePrincipaleAndCampagneId(
                        demande.typeIntrantId(), agriculteur.getCulturePrincipale(), quota.getCampagne().getId())
                .map(bareme -> bareme.getPrixUnitaire() * demande.quantite())
                .orElse(null);

        distribution.setMontantAttendu(montantAttendu);

        Distribution enregistre = distributionRepository.save(distribution);

        if (quota != null) {
            quota.setActif(false);
            quotaAllocationRepository.save(quota);
        }

        stockService.decrementerStock(demande.typeIntrantId(), demande.hangarId(), demande.quantite());

        cacheService.supprimerDemande(reference);

        return enregistre;
    }
    //%d veut dire "insère ici un nombre entier"
    //06 veut dire "sur 6 caractères de large, complète avec des zéros à gauche si le nombre
    //String.format construit une chaîne de texte à partir d'un patron
    private String genererCodeSMS() {
        int code = new Random().nextInt(1_000_000);
        return String.format("%06d", code);
    }
}