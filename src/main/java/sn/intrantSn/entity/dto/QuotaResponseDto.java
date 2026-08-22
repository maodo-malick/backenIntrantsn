package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuotaResponseDto {
    private Long typeIntrantId;
    private String typeIntrantLibelle;
    private Double quantiteAllouee;
    private String uniteMesure;
    private Double montant;
}
