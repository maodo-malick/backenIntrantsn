package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "reception_intrant")
@Data
public class ReceptionIntrant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Double quantiteRecue;
    @Column(nullable = false)
    private String referenceLivraison;
    @Column(nullable = false)
    private LocalDateTime dateReception;
    @ManyToOne
    @JoinColumn(name = "typeIntrant_id")
    private TypeIntrant typeIntrant;
    @ManyToOne
    @JoinColumn(name = "hangar_id")
    private Hangar hangar;
}
