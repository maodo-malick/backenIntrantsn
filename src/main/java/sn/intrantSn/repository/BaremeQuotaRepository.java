package sn.intrantSn.repository;

import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.QuotaAllocation;

import java.util.List;
import java.util.Optional;

public interface BaremeQuotaRepository extends BaseCrudRepository<BaremeQuota,Long>{
    Optional<BaremeQuota> findByTypeIntrantIdAndCulturePrincipaleAndCampagneId(Long typeIntrantId,String culturePrincipale,Long campagneId);
    List<BaremeQuota> findByCulturePrincipaleAndCampagneId(String culturePrincipale, Long campagneId);
}
