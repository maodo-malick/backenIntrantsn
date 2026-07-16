package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.repository.QuotaAllocationRepository;

public interface DistributionService {
    Distribution enregistrerDistribution(Distribution distribution);
}
