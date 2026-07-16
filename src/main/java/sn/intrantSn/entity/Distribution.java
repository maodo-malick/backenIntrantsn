package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Distribution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Double quantiteDistribuee;
    @Column(nullable = false)
    private LocalDateTime dateDistribution;
    @Column(nullable = false)
    private String numeroBon;
    @Column(nullable = false)
    private String codeSecretSMS;
    @ManyToOne
    @JoinColumn(name = "typeIntrant_id")
    private TypeIntrant typeIntrant;
    @ManyToOne
    @JoinColumn(name = "agriculteur_id")
    private Agriculteur agriculteur;
    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;
    @ManyToOne
    @JoinColumn(name = "quota_id")
    private QuotaAllocation quotaAllocation;


}
