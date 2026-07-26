package sn.intrantSn.service;

import sn.intrantSn.entity.TransfertStock;

public interface TransfertStockService {
    TransfertStock initierTransfert(Long hangarSourceId, Long hangarDestinationId, Long typeIntrantId, Double quantite);
    TransfertStock validerTransfertSource(Long transfertId);
    TransfertStock confirmerReceptionTransfert(Long transfertId);
}
