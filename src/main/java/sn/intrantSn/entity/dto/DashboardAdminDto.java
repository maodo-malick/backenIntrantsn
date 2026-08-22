package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class DashboardAdminDto {
    private Long totalHangars;
    private Long totalAgriculteurs;
    private Long totalUtilisateurs;
    private Long distributions30Jours;
    private Long campagnesActives;
    private List<HangarCritiqueDto> hangarsCritiques;
    private List<PointEvolutionDto> evolutionDistributions; // 30 points (jour, quantité)
    private Map<String, Long> repartitionParRegion; // région -> nb agriculteurs
    private List<CampagneProgressDto> campagnesEnCours;

}
