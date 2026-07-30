package sn.intrantSn.entity.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CampagneDto {
    private String libelle;
    private LocalDate dateDebut;
}