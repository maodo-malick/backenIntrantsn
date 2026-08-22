package sn.intrantSn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
public class ActiviteDto {
    private String type; // "RECEPTION", "DISTRIBUTION", "TRANSFERT"
    private String description;
    private LocalDateTime date;
}
