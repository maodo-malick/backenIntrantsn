package sn.intrantSn.entity.dto;

import lombok.Data;
import sn.intrantSn.entity.Hangar;

import java.time.LocalDateTime;
@Data
public class StockResponseDto {
    private Long id;
    private Double quantiteDisponible;
    private LocalDateTime dateDernierMaj;
    private Double seuilAlerte;
    private Long hangar;
}
