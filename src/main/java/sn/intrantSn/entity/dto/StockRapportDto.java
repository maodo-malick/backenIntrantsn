package sn.intrantSn.entity.dto;

public record StockRapportDto(
        String typeIntrant,
        Double quantiteDisponible,
        Double seuilAlerte,
        boolean enAlerte
) {}
