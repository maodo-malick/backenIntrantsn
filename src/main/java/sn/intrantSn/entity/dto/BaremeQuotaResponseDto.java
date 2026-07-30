package sn.intrantSn.entity.dto;

import lombok.Data;

@Data
public class BaremeQuotaResponseDto {
    private Long id;
    private String typeIntrantLibelle;
    private String culturePrincipale;
    private String campagneLibelle;
    private Double quantiteParHectare;
    private Double prixUnitaire;
}