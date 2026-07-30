package sn.intrantSn.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.intrantSn.entity.Agriculteur;

import java.util.List;

public interface AgriculteurRepository extends BaseCrudRepository<Agriculteur,Long> {
    boolean existsByNumeroNational(String cni);
    Page<Agriculteur> findByRegion(String region, Pageable pageable);
    List<Agriculteur> findByHangarIsNotNullAndSurfaceExploiteGreaterThanAndCulturePrincipaleIsNotNull(Double surfaceExploite);
}
