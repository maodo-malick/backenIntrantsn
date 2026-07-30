package sn.intrantSn.entity.dto;

import lombok.Data;
import sn.intrantSn.enums.StatutTransfertEnum;
import java.time.LocalDateTime;

@Data
public class TransfertStockResponseDto {
    private Long id;
    private String hangarSourceNom;
    private String hangarDestinationNom;
    private String typeIntrantLibelle;
    private Double quantiteTransferee;
    private LocalDateTime dateTransfert;
    private StatutTransfertEnum statut;
}