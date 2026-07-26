package sn.intrantSn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    @Positive(message = "Le stock disponible ne peut pas être négatif")
    private Double quantiteDisponible;
    private LocalDateTime dateDernierMaj;
    @Column(nullable = false)
    private Double seuilAlerte;
    @ManyToOne
    @JoinColumn(name = "hangar_id")
    private Hangar hangar;
    @ManyToOne
    @JoinColumn(name = "typeIntrant_id")
    private TypeIntrant typeIntrant;
}
