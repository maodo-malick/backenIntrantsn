package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StockItemDto {
    private String typeIntrantLibelle;
    private Double quantiteDisponible;
    private Double seuilAlerte;
}
