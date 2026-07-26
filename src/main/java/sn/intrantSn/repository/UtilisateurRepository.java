package sn.intrantSn.repository;

import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends BaseCrudRepository<Utilisateur,Long> {

    Optional<Utilisateur> findByEmail(String email);
    @Query(value = "SELECT nextval('numero_mat_seq')", nativeQuery = true)
    Long prochainNumeroMatricule();
}
