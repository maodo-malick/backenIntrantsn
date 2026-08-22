package sn.intrantSn.repository;

import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Distribution;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface DistributionRepository extends BaseCrudRepository<Distribution,Long> {

    List<Distribution> findTop5ByAgriculteurHangarIdOrderByDateDistributionDesc(Long hangarId);
    List<Distribution> findByAgriculteurHangarId(Long hangarId);
    Long countByAgriculteurHangarIdInAndDateDistributionAfter(List<Long> hangarIds, LocalDateTime date);
    Long countByAgriculteurHangarIdInAndDateDistributionBetween(
            List<Long> hangarIds, LocalDateTime debut, LocalDateTime fin);
    //requête native
    @Query(value = "SELECT nextval('numero_bon_seq')", nativeQuery = true)
    Long prochainNumeroSequence();

    @Query("SELECT COUNT(d) FROM Distribution d WHERE d.agriculteur.hangar.id = :hangarId")
    Long countByHangarId(Long hangarId);
     //COALESCE remplace un null par un 0 pour eviter NullPointerException
    @Query("SELECT COALESCE(SUM(d.quantiteDistribuee), 0) FROM Distribution d WHERE d.agriculteur.hangar.id = :hangarId")
    Double sumQuantiteDistribueeByHangarId(Long hangarId);

    @Query("SELECT COUNT(DISTINCT d.agriculteur.id) FROM Distribution d WHERE d.agriculteur.hangar.id = :hangarId")
    Long countBeneficiairesDistinctsByHangarId(Long hangarId);
    @Query("SELECT COUNT(DISTINCT d.agriculteur.id) FROM Distribution d WHERE d.agriculteur.hangar.region = :region")
    Long countBeneficiairesDistinctsByRegion(String region);
    @Query("SELECT COUNT(DISTINCT d.agriculteur.id) FROM Distribution d")
    Long countBeneficiairesDistinctsGlobal();
}
