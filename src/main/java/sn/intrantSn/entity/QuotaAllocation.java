package sn.intrantSn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class QuotaAllocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "campagne_id")
    private Campagne campagne;
    @Column(nullable = false)
    @Positive(message = "La quantité doit être supérieure à 0")
    private Double quantiteAllouee;
    @ManyToOne
    @JoinColumn(name = "agriculteur_id")
    private Agriculteur agriculteur;
    @ManyToOne
    @JoinColumn(name = "typeIntrant_id")
    private TypeIntrant typeIntrant;
    @Column(nullable = false)
    private boolean actif = true;
}
