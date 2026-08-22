package sn.intrantSn.entity.dto;

import lombok.Data;
import sn.intrantSn.enums.StatutCampagneEnum;

import java.time.LocalDate;

@Data
public class CampagneResponseDto {
    private Long id;
    private String libelle;
    private LocalDate dateDebut;
    private boolean quotasGeneres;
    private StatutCampagneEnum statut;
}