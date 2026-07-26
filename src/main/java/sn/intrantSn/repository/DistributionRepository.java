package sn.intrantSn.repository;

import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Distribution;

public interface DistributionRepository extends BaseCrudRepository<Distribution,Long> {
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
