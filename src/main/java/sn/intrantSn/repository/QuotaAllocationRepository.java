package sn.intrantSn.repository;

import sn.intrantSn.entity.QuotaAllocation;

import java.util.Optional;

public interface QuotaAllocationRepository extends BaseCrudRepository<QuotaAllocation,Long> {
    boolean existsByAgriculteurIdAndTypeIntrantId(Long agriculteurId, Long typeIntrantId);
    boolean existsByAgriculteurIdAndTypeIntrantIdAndActifTrue(Long agriculteurId, Long typeIntrantId);
    Optional<QuotaAllocation> findByAgriculteurIdAndTypeIntrantIdAndActifTrue(Long agriculteurId, Long typeIntrantId);

}
