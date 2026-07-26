package sn.intrantSn.entity.dto;

import java.util.List;

public record RapportHangarDto(
        String nomHangar,
        String gestionnaire,
        Double capaciteStockage,
        boolean actif,
        List<StockRapportDto> stocks,
        Long nombreDistributions,
        Double quantiteTotaleDistribuee,
        Long transfertsRecus,
        Long transfertsEnvoyes,
        Long nombreBeneficiaires
) {}
