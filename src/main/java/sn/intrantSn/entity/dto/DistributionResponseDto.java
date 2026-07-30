package sn.intrantSn.entity.dto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.entity.Utilisateur;

import java.time.LocalDateTime;
@Data
public class DistributionResponseDto {
    private String numeroBon;
    private String agriculteur;
    private String typeIntrant;
    private Double quotaAllocation;
    private Double quantiteDistribuee;
    private Double montantAttendu;
    private String hangar;
    private String emetteurDistribution;
    private LocalDateTime dateDistribution;
}
