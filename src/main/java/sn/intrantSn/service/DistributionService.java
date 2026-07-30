package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.entity.dto.DistributionResponseDto;
import sn.intrantSn.repository.QuotaAllocationRepository;

public interface DistributionService {
    String initierDistribution(Distribution distribution);
    Distribution confirmerDistribution(String reference, String codeSaisi);
}
