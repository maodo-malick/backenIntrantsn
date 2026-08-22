package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.*;
import sn.intrantSn.entity.dto.TransfertStockResponseDto;
import sn.intrantSn.enums.StatutTransfertEnum;
import sn.intrantSn.exception.*;
import sn.intrantSn.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransfertStockServiceImpl implements TransfertStockService {

    private final TransfertStockRepository transfertStockRepository;
    private final HangarRepository hangarRepository;
    private final TypeIntrantRepository typeIntrantRepository;
    private final StockRepository stockRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final StockService stockService;

    @Override
    public TransfertStock initierTransfert(Long hangarSourceId, Long hangarDestinationId, Long typeIntrantId, Double quantite) {
        Hangar hangarSource = hangarRepository.findById(hangarSourceId)
                .orElseThrow(() -> new HangarInexistantException("Hangar source introuvable"));
        Hangar hangarDestination = hangarRepository.findById(hangarDestinationId)
                .orElseThrow(() -> new HangarInexistantException("Hangar destination introuvable"));
        TypeIntrant typeIntrant = typeIntrantRepository.findById(typeIntrantId)
                .orElseThrow(() -> new TypeIntrantInexistant("Type d'intrant introuvable"));
        if (!hangarSource.isActif()) {
            throw new HangarInexistantException("Le hangar source n'est pas actif.");
        }
        if (!hangarDestination.isActif()) {
            throw new HangarInexistantException("Le hangar destination n'est pas actif.");
        }
        String email = getEmailUtilisateurConnecte();
        Utilisateur drdr = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (!drdr.getRegion().equals(hangarSource.getRegion())) {
            throw new AccessDeniedException("Vous ne pouvez initier un transfert que pour un hangar de votre région.");
        }

        TransfertStock transfert = new TransfertStock();
        transfert.setHangarSource(hangarSource);
        transfert.setHangarDestination(hangarDestination);
        transfert.setTypeIntrant(typeIntrant);
        transfert.setQuantiteTransferee(quantite);
        transfert.setDateTransfert(LocalDateTime.now());
        transfert.setStatutTransfertEnum(StatutTransfertEnum.EN_ATTENTE);

        return transfertStockRepository.save(transfert);
    }

    @Override
    public TransfertStock validerTransfertSource(Long transfertId) {
        TransfertStock transfert = transfertStockRepository.findById(transfertId)
                .orElseThrow(() -> new TransfertIntrouvableException("Transfert introuvable"));

        String email = getEmailUtilisateurConnecte();
        if (!transfert.getHangarSource().getGestionnaire().getEmail().equals(email)) {
            throw new AccessDeniedException("Vous n'êtes pas le gestionnaire du hangar source.");
        }

        boolean stockSuffisant = stockService.verifierDisponibilite(
                transfert.getTypeIntrant().getId(), transfert.getHangarSource().getId(), transfert.getQuantiteTransferee());

        if (!stockSuffisant) {
            transfert.setStatutTransfertEnum(StatutTransfertEnum.REJETE);
            transfertStockRepository.save(transfert);
            throw new StockInsuffisantException("Stock insuffisant dans le hangar source.");
        }

        stockService.decrementerStock(transfert.getTypeIntrant().getId(), transfert.getHangarSource().getId(), transfert.getQuantiteTransferee());

        transfert.setStatutTransfertEnum(StatutTransfertEnum.CONFIRME);
        return transfertStockRepository.save(transfert);
    }

    @Override
    public TransfertStock confirmerReceptionTransfert(Long transfertId) {
        TransfertStock transfert = transfertStockRepository.findById(transfertId)
                .orElseThrow(() -> new TransfertIntrouvableException("Transfert introuvable"));

        String email = getEmailUtilisateurConnecte();
        if (!transfert.getHangarDestination().getGestionnaire().getEmail().equals(email)) {
            throw new AccessDeniedException("Vous n'êtes pas le gestionnaire du hangar destination.");
        }

        if (transfert.getStatutTransfertEnum() != StatutTransfertEnum.CONFIRME) {
            throw new IllegalStateException("Ce transfert n'est pas encore confirmé côté source.");
        }

        Optional<Stock> stockExistant = stockRepository.findByHangarIdAndTypeIntrantId(
                transfert.getHangarDestination().getId(), transfert.getTypeIntrant().getId());

        if (stockExistant.isPresent()) {
            stockService.incrementerStock(transfert.getTypeIntrant().getId(), transfert.getHangarDestination().getId(), transfert.getQuantiteTransferee());
        } else {
            Stock nouveauStock = new Stock();
            nouveauStock.setHangar(transfert.getHangarDestination());
            nouveauStock.setTypeIntrant(transfert.getTypeIntrant());
            nouveauStock.setQuantiteDisponible(transfert.getQuantiteTransferee());
            nouveauStock.setSeuilAlerte(0.0);
            nouveauStock.setDateDernierMaj(LocalDateTime.now());
            stockRepository.save(nouveauStock);
        }

        transfert.setStatutTransfertEnum(StatutTransfertEnum.VALIDE);
        return transfertStockRepository.save(transfert);
    }
    @Override
    public TransfertStock rejeterTransfert(Long id) {
        TransfertStock transfert = transfertStockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfert introuvable"));
        transfert.setStatutTransfertEnum(StatutTransfertEnum.REJETE);
        return transfertStockRepository.save(transfert);
    }

    @Override
    public List<TransfertStock> getTransfertsInitierParDrdr(String emailUtilisateur) {
        Utilisateur drdr = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new UtilisateurNotFoundException("Aucun Utilisateur avec cet identifiant"));

        List<TransfertStock> transfertStocks = transfertStockRepository
                .findByHangarSourceRegionOrderByDateTransfertDesc(drdr.getRegion());

        return transfertStocks;
    }


    private String getEmailUtilisateurConnecte() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}