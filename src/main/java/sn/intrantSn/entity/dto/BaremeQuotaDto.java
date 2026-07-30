package sn.intrantSn.entity.dto;

import lombok.Data;

@Data
public class BaremeQuotaDto {
    private Long typeIntrantId;
    private String culturePrincipale;
    private Long campagneId;
    private Double quantiteParHectare;
    private Double prixUnitaire;
}