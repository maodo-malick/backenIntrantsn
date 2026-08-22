package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.exception.BaremeDejaExistantException;
import sn.intrantSn.exception.CampagneNotFound;
import sn.intrantSn.exception.TypeIntrantInexistant;
import sn.intrantSn.repository.BaremeQuotaRepository;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.repository.TypeIntrantRepository;

@Service
@RequiredArgsConstructor
public class BaremeQuotaServiceImpl implements BaremeQuotaService{
    private final BaremeQuotaRepository baremeQuotaRepository;
    private final TypeIntrantRepository typeIntrantRepository;
    private final CampagneRepository campagneRepository;
    @Override
    public BaremeQuota creerBareme(Long typeIntrantId, String culturePrincipale, Long campagneId, Double quantiteParHectare) {
        if (baremeQuotaRepository.findByTypeIntrantIdAndCulturePrincipaleAndCampagneId(
                typeIntrantId, culturePrincipale, campagneId).isPresent()) {
            throw new BaremeDejaExistantException("Bareme déjà existant");
        }
        TypeIntrant typeIntrant = typeIntrantRepository.findById(typeIntrantId)
                .orElseThrow(()-> new  TypeIntrantInexistant("Aucun intrant de ce type n'a été trouver"));
        Campagne campagne = campagneRepository.findById(campagneId)
                .orElseThrow(()-> new CampagneNotFound("Campagne clot ou non trouvée"));
        BaremeQuota baremeQuota = new BaremeQuota();
        baremeQuota.setTypeIntrant(typeIntrant);
        baremeQuota.setCulturePrincipale(culturePrincipale);
        baremeQuota.setCampagne(campagne);
        baremeQuota.setQuantiteParHectare(quantiteParHectare);
        BaremeQuota nouveauBareme = baremeQuotaRepository.save(baremeQuota);
        return nouveauBareme;
    }

    @Override
    public BaremeQuota creerBareme2(Long typeIntrantId, String culturePrincipale, Long campagneId, Double quantiteParHectare, Double prixUnitaire) {
        if (baremeQuotaRepository.findByTypeIntrantIdAndCulturePrincipaleAndCampagneId(typeIntrantId, culturePrincipale, campagneId).isPresent()) {
            throw new BaremeDejaExistantException("Bareme déjà existant");
        }
        TypeIntrant typeIntrant = typeIntrantRepository.findById(typeIntrantId)
                .orElseThrow(() -> new TypeIntrantInexistant("Aucun intrant de ce type n'a été trouvé"));
        Campagne campagne = campagneRepository.findById(campagneId)
                .orElseThrow(() -> new CampagneNotFound("Campagne clôturée ou non trouvée"));

        BaremeQuota baremeQuota = new BaremeQuota();
        baremeQuota.setTypeIntrant(typeIntrant);
        baremeQuota.setCulturePrincipale(culturePrincipale);
        baremeQuota.setCampagne(campagne);
        baremeQuota.setQuantiteParHectare(quantiteParHectare);
        baremeQuota.setPrixUnitaire(prixUnitaire);
        return baremeQuotaRepository.save(baremeQuota);
    }
}
