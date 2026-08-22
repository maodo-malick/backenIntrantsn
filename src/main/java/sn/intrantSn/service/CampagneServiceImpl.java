package sn.intrantSn.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.enums.StatutCampagneEnum;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;

import java.time.LocalDate;
import java.util.List;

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


        List<Campagne> campagnesActives = campagneRepository.findByStatut(StatutCampagneEnum.ACTIVE);
        campagnesActives.forEach(c -> c.setStatut(StatutCampagneEnum.CLOTUREE));
        campagneRepository.saveAll(campagnesActives);
        Campagne campagne = new Campagne();
        campagne.setLibelle(libelle);
        campagne.setDateDebut(dateDebut);
        campagne.setQuotasGeneres(false);
        campagne.setStatut(StatutCampagneEnum.ACTIVE);
        Campagne sauvegardee = campagneRepository.save(campagne);

        quotaBatchService.genererQuotasPourCampagne(sauvegardee);

        return sauvegardee;
    }
}
