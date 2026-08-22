package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HangarCritiqueDto {
    private String nomHangar;
    private String region;
    private Double pourcentage;
    // constructeur + @Getter
}
