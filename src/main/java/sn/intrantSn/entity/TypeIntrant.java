package sn.intrantSn.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import sn.intrantSn.enums.CategorieIntrantEnum;

import java.util.List;

@Entity
@Table(name = "type_intrant")
@Data
public class TypeIntrant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String codeIntrant;
    @Column(nullable = false)
    private String libelle;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CategorieIntrantEnum categorie;
    @Column(nullable = false)
    private String uniteMesure;
    @Column(nullable = false)
    private String description;
    @OneToMany(mappedBy = "typeIntrant", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Stock> stockList;
    @OneToMany(mappedBy = "typeIntrant", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<ReceptionIntrant> receptionIntrantList;
}
