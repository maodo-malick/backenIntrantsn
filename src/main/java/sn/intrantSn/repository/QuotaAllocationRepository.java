package sn.intrantSn.repository;

import io.micrometer.common.KeyValue;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.dto.BesoinCampagneDto;

import java.util.List;
import java.util.Optional;

public interface QuotaAllocationRepository extends BaseCrudRepository<QuotaAllocation,Long> {
    boolean existsByAgriculteurIdAndTypeIntrantId(Long agriculteurId, Long typeIntrantId);
    boolean existsByAgriculteurIdAndTypeIntrantIdAndActifTrue(Long agriculteurId, Long typeIntrantId);
    Optional<QuotaAllocation> findByAgriculteurIdAndTypeIntrantIdAndActifTrue(Long agriculteurId, Long typeIntrantId);
    @Modifying
    @Query("UPDATE QuotaAllocation q SET q.actif = false WHERE q.actif = true")
    void desactiverTousLesQuotasActifs();

    boolean existsByAgriculteurIdAndTypeIntrantIdAndCampagneId(Long agriculteurId, Long typeIntrantId, Long campagneId);
    @Query("SELECT new sn.intrantSn.entity.dto.BesoinCampagneDto(q.typeIntrant.id, q.typeIntrant.libelle, SUM(q.quantiteAllouee)) " +
            "FROM QuotaAllocation q WHERE q.campagne.id = :campagneId GROUP BY q.typeIntrant.id, q.typeIntrant.libelle")
    List<BesoinCampagneDto> calculerBesoinsParTypeIntrant(Long campagneId);
    List<QuotaAllocation> findByAgriculteurIdAndActifTrue(Long agriculteurId);
    Long countByCampagne(Campagne campagne);
    Long countByCampagneAndActifFalse(Campagne campagne);
}
