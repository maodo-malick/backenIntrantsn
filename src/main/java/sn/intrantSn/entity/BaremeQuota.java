package sn.intrantSn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Table(name = "bareme_quota")
@Data
public class BaremeQuota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "campagne_id")
    private Campagne campagne;
    @Column(nullable = false)
    private String culturePrincipale;
    @Column(nullable = false)
    @Positive(message = "une Valeur Positive")
    private Double quantiteParHectare;
    @Column(nullable = false)
    private Double prixUnitaire;
    @ManyToOne
    @JoinColumn(name = "typeIntrant_id")
    private TypeIntrant typeIntrant;
}
