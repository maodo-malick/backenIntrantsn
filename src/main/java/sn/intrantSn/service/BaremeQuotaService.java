package sn.intrantSn.service;

import sn.intrantSn.entity.BaremeQuota;

public interface BaremeQuotaService {
    BaremeQuota creerBareme(Long typeIntrant,String culturePrincipale,Long campagneId,Double quantiteParHectare);
}
