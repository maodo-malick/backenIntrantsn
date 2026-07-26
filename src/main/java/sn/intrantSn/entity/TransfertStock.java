package sn.intrantSn.entity;

import jakarta.persistence.*;
import lombok.Data;
import sn.intrantSn.enums.StatutTransfertEnum;

import java.time.LocalDateTime;

@Entity
@Table(name = "transfert_stock")
@Data
public class TransfertStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Double quantiteTransferee;
    @Column(nullable = false)
    private LocalDateTime dateTransfert;
    @Enumerated(EnumType.STRING)
    private StatutTransfertEnum statutTransfertEnum;
    @ManyToOne
    @JoinColumn(name = "hangar_source_id")
    private Hangar hangarSource;
    @ManyToOne
    @JoinColumn(name = "hangar_destination_id")
    private Hangar hangarDestination;
    @ManyToOne
    @JoinColumn(name = "type_intrant_id")
    private TypeIntrant typeIntrant;
}
