package sn.intrantSn.repository;

import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.TypeIntrant;

import java.util.List;
import java.util.Optional;

public interface BaremeQuotaRepository extends BaseCrudRepository<BaremeQuota,Long>{
    Optional<BaremeQuota> findByTypeIntrantIdAndCulturePrincipaleAndCampagneId(Long typeIntrantId,String culturePrincipale,Long campagneId);
    List<BaremeQuota> findByCulturePrincipaleAndCampagneId(String culturePrincipale, Long campagneId);
    Optional<BaremeQuota> findByCampagneAndTypeIntrant(Campagne campagne, TypeIntrant typeIntrant);
}
