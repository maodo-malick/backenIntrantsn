package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Hangar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String codeHangar;
    @Column(nullable = false)
    private String nomHangar;
    @Column(nullable = false)
    private Double capaciteStockage;
    @Column(nullable = false)
    private String region;
    @Column(nullable = false)
    private String departement;
    @Column(nullable = false)
    private String commune;
    @Column(nullable = false)
    private String adresse;
    @Column(nullable = false)
    private Boolean actif = true;
    @OneToMany(mappedBy = "hangar", fetch = FetchType.LAZY)
    private List<Stock> stock;
    @OneToMany(mappedBy = "hangar", fetch = FetchType.LAZY)
    private List<ReceptionIntrant> receptionIntrants;
    @OneToMany(mappedBy = "hangar")
    private List<Agriculteur> agriculteurs;
}
