package sn.intrantSn.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;

public interface UtilisateurService {
    Utilisateur creerUtilisateur(Utilisateur utilisateur);
    Page<Utilisateur> listerUtilisateur(Pageable pageable);
}
