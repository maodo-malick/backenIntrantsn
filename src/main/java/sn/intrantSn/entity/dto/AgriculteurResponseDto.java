package sn.intrantSn.entity.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AgriculteurResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private String region;
    private String departement;
    private String commune;
    private Double surfaceExploite;
    private String culturePrincipale;
    private LocalDateTime dateEnrolement;
}
