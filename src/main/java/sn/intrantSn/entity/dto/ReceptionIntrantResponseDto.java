package sn.intrantSn.entity.dto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.TypeIntrant;

import java.time.LocalDateTime;
@Data
public class ReceptionIntrantResponseDto {
    private Long id;
    private Double quantiteRecue;
    private String referenceLivraison;
    private LocalDateTime dateReception;
    private Long typeIntrant;
    private Long hangar;
}
