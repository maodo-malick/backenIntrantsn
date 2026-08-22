package sn.intrantSn.repository;

import sn.intrantSn.entity.ReceptionIntrant;

import java.util.List;

public interface ReceptionIntrantRepository extends BaseCrudRepository<ReceptionIntrant,Long> {
    List<ReceptionIntrant> findTop5ByHangarIdOrderByDateReceptionDesc(Long hangarId);
}
