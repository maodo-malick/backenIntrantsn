package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.exception.AgriculteurNotFound;
import sn.intrantSn.exception.QuotaDejaExistantException;
import sn.intrantSn.repository.AgriculteurRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;
import sn.intrantSn.repository.TypeIntrantRepository;

@Service
@RequiredArgsConstructor
public class QuotaServiceImpl implements QuotaService {
    private final QuotaAllocationRepository quotaRepository;
    private final TypeIntrantRepository typeIntrantRepository;
    private final AgriculteurRepository agriculteurRepository;

    @Override
    public QuotaAllocation allouerQuota(String campagneAgricole,Double quantite,Long agriculteurId, Long typeIntrantId) {
        boolean existeDeja = quotaRepository.existsByAgriculteurIdAndTypeIntrantIdAndActifTrue(agriculteurId, typeIntrantId);
        if (existeDeja) {
            throw new QuotaDejaExistantException("Un quota actif existe déjà pour cet agriculteur et ce type d'intrant.");
        }
        Agriculteur agriculteur = agriculteurRepository.findById(agriculteurId)
                .orElseThrow(() -> new AgriculteurNotFound("Agriculteur introuvable avec l'ID : " + agriculteurId));
        TypeIntrant typeIntrant = typeIntrantRepository.findById(typeIntrantId)
                .orElseThrow(() -> new RuntimeException("Type d'intrant introuvable avec l'ID : " + typeIntrantId));
        QuotaAllocation nouveauQuota = new QuotaAllocation();
        nouveauQuota.setAgriculteur(agriculteur);
        nouveauQuota.setTypeIntrant(typeIntrant);
        nouveauQuota.setCampagneAgricole(campagneAgricole);
        nouveauQuota.setQuantiteAllouee(quantite);
        nouveauQuota.setActif(true);
        return quotaRepository.save(nouveauQuota);
    }
    public boolean verifierDisponibiliteQuota(Long agriculteurId, Long typeIntrantId, Double quantiteDemandee) {
        QuotaAllocation quota = quotaRepository.findByAgriculteurIdAndTypeIntrantIdAndActifTrue(agriculteurId, typeIntrantId)
                .orElseThrow(() -> new RuntimeException("Aucun quota actif trouvé pour cet agriculteur et ce type d'intrant"));

        return quota.isActif();
    }
}
