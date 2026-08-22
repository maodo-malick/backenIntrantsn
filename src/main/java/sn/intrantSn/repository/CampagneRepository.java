package sn.intrantSn.repository;

import io.micrometer.common.KeyValues;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.enums.StatutCampagneEnum;

import java.time.LocalDate;
import java.util.List;

public interface CampagneRepository extends BaseCrudRepository<Campagne,Long>{
    List<Campagne> findByDateDebutLessThanEqualAndQuotasGeneresIsFalse(LocalDate dateDebut, boolean quotasGeneres);
    Long countByQuotasGeneresTrue();

    List<Campagne> findByQuotasGeneresTrue();
    List<Campagne> findByStatut(StatutCampagneEnum statut);
}
