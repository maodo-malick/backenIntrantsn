package sn.intrantSn.repository;

import sn.intrantSn.entity.Stock;

import java.util.Optional;

public interface StockRepository extends BaseCrudRepository<Stock,Long> {
    Optional<Stock> findByHangarIdAndTypeIntrantId(Long hangarId, Long typeIntrantId);
}
