package sn.intrantSn.entity.dto;

import lombok.Data;

@Data
public class HangarResponseDto {
    private Long id;
    private String codeHangar;
    private String nomHangar;
    private Double capaciteStockage;
    private String region;
    private String departement;
    private String commune;
    private String adresse;
    private Boolean actif;
    private UtilisateurResponseDto gestionnaire;
}
