package sn.intrantSn.entity.dto;

import lombok.Data;

@Data
public class QuotaAllocationResponseDto {
    private Long id;
    private String agriculteurNom;
    private String typeIntrantLibelle;
    private String campagneLibelle;
    private Double quantiteAllouee;
    private boolean actif;
}