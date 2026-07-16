package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "agriculteurs")
@Data
public class Agriculteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(unique = true,nullable = false)
    private String telephone;
    @Column(unique = true,nullable = false)
    private String numeroNational;
    @Column(nullable = false)
    private String departement;
    @Column(nullable = false)
    private String commune;
    @Column(nullable = false)
    private Double surfaceExploite;
    @Column(nullable = false)
    private String region;
    @Column(nullable = false)
    private String culturePrincipale;
    private LocalDateTime dateEnrolement;
    private LocalDateTime dateModifiee;
    @ManyToOne
    @JoinColumn(name = "hangar_id")
    private Hangar hangar;

}
