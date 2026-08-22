package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;
import sn.intrantSn.enums.StatutCampagneEnum;

import java.time.LocalDate;

@Entity
@Data
public class Campagne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String libelle; // "2026-2027"
    private LocalDate dateDebut;
    private boolean quotasGeneres = false;
    @Enumerated(EnumType.STRING)
    private StatutCampagneEnum statut = StatutCampagneEnum.ACTIVE;
}
