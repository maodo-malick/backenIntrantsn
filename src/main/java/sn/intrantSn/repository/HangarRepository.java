package sn.intrantSn.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Hangar;

import java.util.List;

public interface HangarRepository extends BaseCrudRepository<Hangar,Long> {
    List<Hangar> findByRegion(String region);                      // pour les agrégats (rapports)
    Page<Hangar> findByRegion(String region, Pageable pageable);    // pour la liste paginée
    @Query("SELECT DISTINCT h.region FROM Hangar h")
    List<String> findToutesLesRegions();
}
