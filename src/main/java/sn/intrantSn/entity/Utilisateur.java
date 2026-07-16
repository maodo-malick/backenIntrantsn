package com.groupeisi.intrantsnbackend.entity;

import com.groupeisi.intrantsnbackend.enums.RoleEnum;
import com.groupeisi.intrantsnbackend.enums.StatutEnum;
import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "utilisateurs")

public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(nullable = false)
    private String telephone;
    @Column(unique = true)
    private String email;
    @Column(nullable = false)
    private String motDePasse;
    private RoleEnum role;
    private StatutEnum statut;
    @Column(nullable = false)
    private String matricule;
    private LocalDateTime dateAjout;
    private String region;
}
