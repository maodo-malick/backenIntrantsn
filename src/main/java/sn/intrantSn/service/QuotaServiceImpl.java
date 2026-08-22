package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.exception.*;
import sn.intrantSn.repository.AgriculteurRepository;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;
import sn.intrantSn.repository.TypeIntrantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuotaServiceImpl implements QuotaService {
    private final QuotaAllocationRepository quotaRepository;
    private final TypeIntrantRepository typeIntrantRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final CampagneRepository campagneRepository;

    @Override
    public QuotaAllocation allouerQuota(Long campagneId,Double quantite,Long agriculteurId, Long typeIntrantId) {
        boolean existeDeja = quotaRepository.existsByAgriculteurIdAndTypeIntrantIdAndActifTrue(agriculteurId, typeIntrantId);
        if (existeDeja) {
            throw new QuotaDejaExistantException("Un quota actif existe déjà pour cet agriculteur et ce type d'intrant.");
        }
        Agriculteur agriculteur = agriculteurRepository.findById(agriculteurId)
                .orElseThrow(() -> new AgriculteurNotFound("Agriculteur introuvable avec l'ID : " + agriculteurId));
        TypeIntrant typeIntrant = typeIntrantRepository.findById(typeIntrantId)
                .orElseThrow(() -> new TypeIntrantInexistant("Type d'intrant introuvable avec l'ID : " + typeIntrantId));
        Campagne campagne = campagneRepository.findById(campagneId)
                .orElseThrow(()-> new CampagneNotFound("Campagne cloturée ou inexistante"));
        QuotaAllocation nouveauQuota = new QuotaAllocation();
        nouveauQuota.setAgriculteur(agriculteur);
        nouveauQuota.setTypeIntrant(typeIntrant);
        nouveauQuota.setCampagne(campagne);
        nouveauQuota.setQuantiteAllouee(quantite);
        nouveauQuota.setActif(true);
        return quotaRepository.save(nouveauQuota);
    }

    @Override
    public List<QuotaAllocation> getQuotasActifsParAgriculteur(Long agriculteurId) {
      return quotaRepository.findByAgriculteurIdAndActifTrue(agriculteurId);
    }

    public boolean verifierDisponibiliteQuota(Long agriculteurId, Long typeIntrantId, Double quantiteDemandee) {
        QuotaAllocation quota = quotaRepository.findByAgriculteurIdAndTypeIntrantIdAndActifTrue(agriculteurId, typeIntrantId)
                .orElseThrow(() -> new QuotaIntrouvableException("Aucun quota actif trouvé pour cet agriculteur et ce type d'intrant"));

        return quota.isActif();
    }
}
