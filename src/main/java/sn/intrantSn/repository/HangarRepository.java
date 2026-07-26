package sn.intrantSn.repository;

import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Hangar;

import java.util.List;

public interface HangarRepository extends BaseCrudRepository<Hangar,Long> {
   List<Hangar> findByRegion(String region);
    @Query("SELECT DISTINCT h.region FROM Hangar h")
    List<String> findToutesLesRegions();
}
