package sn.intrantSn.repository;

import sn.intrantSn.entity.Agriculteur;

import java.util.List;

public interface AgriculteurRepository extends BaseCrudRepository<Agriculteur,Long> {
    boolean existsByNumeroNational(String cni);
    List<Agriculteur> findAgriculteursByRegion(String region);
    List<Agriculteur> findByHangarIsNotNullAndSurfaceExploiteGreaterThanAndCulturePrincipaleIsNotNull(Double surfaceExploite);
}
