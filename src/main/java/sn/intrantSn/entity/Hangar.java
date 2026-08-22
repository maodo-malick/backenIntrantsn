package sn.intrantSn.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Hangar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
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
    private boolean actif = true;
    @OneToMany(mappedBy = "hangar", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Stock> stock;
    @OneToMany(mappedBy = "hangar", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<ReceptionIntrant> receptionIntrants;
    @OneToMany(mappedBy = "hangar")
    @JsonIgnore
    private List<Agriculteur> agriculteurs;
    @ManyToOne
    @JoinColumn(name = "gestionnaire_id")
    private Utilisateur gestionnaire;
    @ManyToOne
    @JoinColumn(name = "distributeur_id")
    private Utilisateur distributeur;
}
