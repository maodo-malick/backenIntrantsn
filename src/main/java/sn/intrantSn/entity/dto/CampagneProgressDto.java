package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CampagneProgressDto {
    private String libelle;
    private Long quotasGeneres;
    private Long quotasConsommes;
}
