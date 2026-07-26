package sn.intrantSn.service;

import sn.intrantSn.entity.Stock;

public interface StockService {
    Stock creerStock(Stock stock);
    boolean verifierDisponibilite(Long typeIntrantId, Long hangarId, Double quantiteDemandee);
    Stock decrementerStock(Long typeIntrantId, Long hangarId, Double quantite);
    Stock incrementerStock(Long typeIntrantId, Long hangarId, Double quantite);
}
