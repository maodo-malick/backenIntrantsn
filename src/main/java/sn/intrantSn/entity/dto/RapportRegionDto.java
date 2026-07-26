package sn.intrantSn.entity.dto;

import java.util.List;

public record RapportRegionDto(
        String region,
        List<RapportHangarDto> rapportsHangars,
        Long nombreTotalDistributions,
        Double quantiteTotaleDistribuee,
        Long nombreBeneficiairesDistinctsRegion
) {}
