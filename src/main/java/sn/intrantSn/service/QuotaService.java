package sn.intrantSn.service;

import sn.intrantSn.entity.QuotaAllocation;

public interface QuotaService {
    QuotaAllocation allouerQuota(String campagneAgricole,Double quantite,Long agriculteurId, Long typeIntrantId );

}
