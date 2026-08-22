package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class StockHangarDto {
    private Long hangarId;
    private String nomHangar;
    private Double capaciteStockage;
    private Double quantiteTotaleStockee;
    private List<StockItemDto> stocks;
    private List<ActiviteDto> activitesRecentes;
}
