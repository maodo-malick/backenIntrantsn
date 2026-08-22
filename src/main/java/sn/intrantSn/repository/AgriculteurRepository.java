package sn.intrantSn.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.QuotaAllocation;

import java.util.List;
import java.util.Optional;

public interface AgriculteurRepository extends BaseCrudRepository<Agriculteur,Long> {
    boolean existsByNumeroNational(String cni);
    Page<Agriculteur> findByRegion(String region, Pageable pageable);
    List<Agriculteur> findByHangarIsNotNullAndSurfaceExploiteGreaterThanAndCulturePrincipaleIsNotNull(Double surfaceExploite);
    List<Agriculteur> findByRegionAndNomContainingIgnoreCaseOrRegionAndTelephoneContaining(
            String region1, String nom, String region2, String telephone);
    Optional<Agriculteur> findByNumeroNationalAndRegion(String numeroNational, String region);
    Long countByHangarId(Long hangarId);
    Long countByHangarIdIn(List<Long> hangarIds);
    Page<Agriculteur> findByHangarId(Long id, Pageable pageable);
}
