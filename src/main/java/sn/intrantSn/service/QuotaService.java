package sn.intrantSn.service;

import sn.intrantSn.entity.QuotaAllocation;

import java.util.List;

public interface QuotaService {
    QuotaAllocation allouerQuota(Long campagneId,Double quantite,Long agriculteurId, Long typeIntrantId );
    List<QuotaAllocation> getQuotasActifsParAgriculteur(Long agriculteurId);
}
