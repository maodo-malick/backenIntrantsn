package sn.intrantSn.service;

import sn.intrantSn.entity.TransfertStock;
import sn.intrantSn.entity.dto.TransfertStockResponseDto;

import java.util.List;

public interface TransfertStockService {
    TransfertStock initierTransfert(Long hangarSourceId, Long hangarDestinationId, Long typeIntrantId, Double quantite);
    TransfertStock validerTransfertSource(Long transfertId);
    TransfertStock confirmerReceptionTransfert(Long transfertId);
    TransfertStock rejeterTransfert(Long id);
    List<TransfertStock> getTransfertsInitierParDrdr(String emailUtilisateur);
}
