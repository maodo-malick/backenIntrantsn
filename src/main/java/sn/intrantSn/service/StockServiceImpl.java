package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.repository.StockRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {
    private final StockRepository stockRepository;
    @Override
    public Stock creerStock(Stock stock) {
        stock.setDateDernierMaj(LocalDateTime.now());
       stockRepository.save(stock);
        return stock;
    }

    @Override
    public boolean verifierDisponibilite(Long typeIntrantId, Long hangarId, Double quantiteDemandee) {
        return stockRepository.findByHangarIdAndTypeIntrantId(hangarId,typeIntrantId)
                .map(stock->stock.getQuantiteDisponible()>=quantiteDemandee)
                .orElse(false);

    }


    @Override
    public Stock decrementerStock(Long typeIntrantId, Long hangarId, Double quantite) {
        Stock stock = stockRepository.findByHangarIdAndTypeIntrantId(hangarId, typeIntrantId)
                .orElseThrow(() -> new RuntimeException("Stock introuvable"));
        stock.setQuantiteDisponible(stock.getQuantiteDisponible() - quantite);
        stock.setDateDernierMaj(LocalDateTime.now());
        return stockRepository.save(stock);
    }
    @Override
    public Stock incrementerStock(Long typeIntrantId, Long hangarId, Double quantite) {
        Stock stock = stockRepository.findByHangarIdAndTypeIntrantId(hangarId, typeIntrantId)
                .orElseThrow(() -> new RuntimeException("Stock introuvable"));
        stock.setQuantiteDisponible(stock.getQuantiteDisponible() + quantite);
        stock.setDateDernierMaj(LocalDateTime.now());
        return stockRepository.save(stock);
    }
}
