package sn.intrantSn.repository;

import sn.intrantSn.entity.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends BaseCrudRepository<Utilisateur,Long> {

    Optional<Utilisateur> findByEmail(String email);
}
