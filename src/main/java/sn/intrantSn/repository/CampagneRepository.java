package sn.intrantSn.repository;

import sn.intrantSn.entity.Campagne;

import java.time.LocalDate;
import java.util.List;

public interface CampagneRepository extends BaseCrudRepository<Campagne,Long>{
    List<Campagne> findByDateDebutLessThanEqualAndQuotasGeneresIsFalse(LocalDate dateDebut, boolean quotasGeneres);
}
