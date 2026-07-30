package sn.intrantSn.entity.dto;

import lombok.Data;

@Data
public class QuotaAllocationDto {
    private Long campagneId;
    private Long agriculteurId;
    private Long typeIntrantId;
    private Double quantiteAllouee;
}