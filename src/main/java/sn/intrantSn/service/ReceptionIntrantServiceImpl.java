package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.ReceptionIntrant;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.repository.ReceptionIntrantRepository;
import sn.intrantSn.repository.StockRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReceptionIntrantServiceImpl implements ReceptionIntrantService{
    private final ReceptionIntrantRepository receptionIntrantRepository;
    private final StockRepository stockRepository;
    @Override
    public ReceptionIntrant enregistrerReception(ReceptionIntrant reception) {
        reception.setDateReception(LocalDateTime.now());
       ReceptionIntrant receptionSauvegardee =  receptionIntrantRepository.save(reception);
        Optional<Stock>stockExistant = stockRepository.findByHangarIdAndTypeIntrantId(receptionSauvegardee.getHangar().getId(),receptionSauvegardee.getTypeIntrant().getId());
        if (stockExistant.isPresent()){
            Stock stockMisAjour = stockExistant.get();
            stockMisAjour.setQuantiteDisponible(stockMisAjour.getQuantiteDisponible()+reception.getQuantiteRecue());
            stockMisAjour.setDateDernierMaj(LocalDateTime.now());
            stockRepository.save(stockMisAjour);
        }else{
            Stock stock = new Stock();
            stock.setQuantiteDisponible(reception.getQuantiteRecue());
            stock.setSeuilAlerte(reception.getQuantiteRecue() * 0.2);
            stock.setHangar(reception.getHangar());
            stock.setTypeIntrant(reception.getTypeIntrant());
            stock.setDateDernierMaj(LocalDateTime.now());
            stockRepository.save(stock);
        }
        return receptionSauvegardee;
    }
}
