package sn.intrantSn.repository;

import sn.intrantSn.entity.TransfertStock;
import sn.intrantSn.enums.StatutTransfertEnum;

import java.util.List;

public interface TransfertStockRepository extends BaseCrudRepository<TransfertStock,Long> {
    List<TransfertStock> findByHangarSourceIdAndStatutTransfertEnum(Long hangarSourceId, StatutTransfertEnum statut);
    Long countByHangarDestinationIdAndStatutTransfertEnum(Long hangarId, StatutTransfertEnum statut);
    Long countByHangarSourceIdAndStatutTransfertEnum(Long hangarId, StatutTransfertEnum statut);
    List<TransfertStock> findTop5ByHangarSourceIdOrHangarDestinationIdOrderByDateTransfertDesc(
            Long hangarSourceId, Long hangarDestinationId);
    List<TransfertStock> findByHangarSourceIdOrHangarDestinationIdOrderByDateTransfertDesc(
            Long hangarSourceId, Long hangarDestinationId);
    List<TransfertStock> findByHangarSourceRegionOrderByDateTransfertDesc(String region);
}
