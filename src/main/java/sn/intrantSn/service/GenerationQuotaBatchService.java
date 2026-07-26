package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.*;
import sn.intrantSn.repository.*;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenerationQuotaBatchService {

    private final CampagneRepository campagneRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final BaremeQuotaRepository baremeQuotaRepository;
    private final QuotaAllocationRepository quotaAllocationRepository;

    @Scheduled(cron = "* * 1 * * *") // tous les jours à 1h du matin
    public void genererQuotasCampagnesActives() {
        List<Campagne> campagnesAOuvrir = campagneRepository
                .findByDateDebutLessThanEqualAndQuotasGeneresIsFalse(LocalDate.now(), false);

        for (Campagne campagne : campagnesAOuvrir) {
            genererQuotasPourCampagne(campagne);
        }
    }

    public void genererQuotasPourCampagne(Campagne campagne) {
        List<Agriculteur> agriculteursEligibles = agriculteurRepository
                .findByHangarIsNotNullAndSurfaceExploiteGreaterThanAndCulturePrincipaleIsNotNull(0.0);

        for (Agriculteur agriculteur : agriculteursEligibles) {
            List<BaremeQuota> baremes = baremeQuotaRepository
                    .findByCulturePrincipaleAndCampagneId(agriculteur.getCulturePrincipale(), campagne.getId());

            for (BaremeQuota bareme : baremes) {
                boolean dejaAlloue = quotaAllocationRepository
                        .existsByAgriculteurIdAndTypeIntrantIdAndCampagneId(agriculteur.getId(), bareme.getTypeIntrant().getId(), campagne.getId());

                if (dejaAlloue) continue;

                Double quantiteAllouee = agriculteur.getSurfaceExploite() * bareme.getQuantiteParHectare();

                QuotaAllocation quota = new QuotaAllocation();
                quota.setAgriculteur(agriculteur);
                quota.setTypeIntrant(bareme.getTypeIntrant());
                quota.setCampagne(campagne);
                quota.setQuantiteAllouee(quantiteAllouee);
                quota.setActif(true);
                quotaAllocationRepository.save(quota);
            }
        }

        campagne.setQuotasGeneres(true);
        campagneRepository.save(campagne);
    }
}