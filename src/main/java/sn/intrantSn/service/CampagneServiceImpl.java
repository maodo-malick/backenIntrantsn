package sn.intrantSn.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CampagneServiceImpl implements CampagneService {
    private final CampagneRepository campagneRepository;
    private final GenerationQuotaBatchService quotaBatchService;
    private final QuotaAllocationRepository quotaAllocationRepository;

    @Override
    @Transactional
    public Campagne creerCampagne(String libelle, LocalDate dateDebut) {
        quotaAllocationRepository.desactiverTousLesQuotasActifs();

        Campagne campagne = new Campagne();
        campagne.setLibelle(libelle);
        campagne.setDateDebut(dateDebut);
        campagne.setQuotasGeneres(false);
        Campagne newCampagne = campagneRepository.save(campagne);

        quotaBatchService.genererQuotasPourCampagne(newCampagne);

        return newCampagne;
    }
}
