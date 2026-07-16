package sn.intrantSn.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.exception.AgriculteurNotFound;
import sn.intrantSn.repository.AgriculteurRepository;
import sn.intrantSn.repository.DistributionRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class DistributionServiceImpl implements DistributionService {
    private final QuotaAllocationRepository quotaAllocationRepository;
    private final DistributionRepository distributionRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final StockService stockService;
    @Override
    public Distribution enregistrerDistribution( Distribution distribution) {
        Optional<Agriculteur> agriculteur = agriculteurRepository.findById(distribution.getAgriculteur().getId());
        if (agriculteur.isEmpty()){
            throw new AgriculteurNotFound("Aucun agriculteur avec cet identifiant");
        }
        if(quotaAllocationRepository.existsByAgriculteurIdAndTypeIntrantId())
    }
}
