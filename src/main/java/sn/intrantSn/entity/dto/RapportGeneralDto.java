package sn.intrantSn.entity.dto;

import java.util.List;

public record RapportGeneralDto(
        List<RapportRegionDto> rapportsRegions,
        Long nombreTotalDistributions,
        Double quantiteTotaleDistribuee,
        Long nombreBeneficiairesTotal
) {}
