package sn.intrantSn.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.enums.RoleEnum;

import java.util.List;
import java.util.Optional;

public interface UtilisateurRepository extends BaseCrudRepository<Utilisateur,Long> {

    Optional<Utilisateur> findByEmail(String email);
    @Query(value = "SELECT nextval('numero_mat_seq')", nativeQuery = true)
    Long prochainNumeroMatricule();
    Page<Utilisateur> findByRole(RoleEnum role, Pageable pageable);
    List<Utilisateur> findByRoleAndRegion(RoleEnum role, String region);
}
