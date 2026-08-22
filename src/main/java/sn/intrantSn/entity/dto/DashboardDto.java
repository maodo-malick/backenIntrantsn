package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;
@Data
@AllArgsConstructor
public class DashboardDto {
    private Long nombreAgriculteurs;
    private Map<String, Double> distributionParCategorie; // catégorie -> quantité totale
    private List<ActiviteDto> activitesRecentes;
    private List<StockItemDto> ruptures;

}