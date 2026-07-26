package sn.intrantSn.entity.dto;

import lombok.Data;
import sn.intrantSn.enums.RoleEnum;
import sn.intrantSn.enums.StatutEnum;

import java.time.LocalDateTime;
@Data
public class UtilisateurResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private RoleEnum role;
    private StatutEnum statut;
    private String matricule;
    private String region;
    private LocalDateTime dateAjout;


}
