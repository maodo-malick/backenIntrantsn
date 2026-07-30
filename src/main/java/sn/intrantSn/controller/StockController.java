package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.StockResponseDto;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.service.StockService;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<StockResponseDto>creerStock(@RequestBody @Valid Stock stock){
        stockService.creerStock(stock);
        StockResponseDto responseDto = new StockResponseDto();
        responseDto.setId(stock.getId());
        responseDto.setDateDernierMaj(stock.getDateDernierMaj());
        responseDto.setQuantiteDisponible(stock.getQuantiteDisponible());
        responseDto.setSeuilAlerte(stock.getSeuilAlerte());
        responseDto.setHangar(stock.getHangar().getId());
        return ResponseEntity.ok(responseDto);
    }
    @GetMapping("disponibilite")
    @PreAuthorize("hasAnyRole('ADMIN', 'GESTIONNAIRE')")
    public boolean verifierDisponibilite(@RequestParam Long typeIntrantId, @RequestParam Long hangarId, @RequestParam Double quantiteDemandee){
      boolean disponible=  stockService.verifierDisponibilite(typeIntrantId,hangarId,quantiteDemandee);
        return disponible;

    }
    @PatchMapping("decrementer")
    @PreAuthorize("hasAnyRole('ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<StockResponseDto>decrementerStock(@RequestParam Long typeIntrantId, @RequestParam Long hangarId, @RequestParam Double quantiteDemandee){
        Stock stock=stockService.decrementerStock(typeIntrantId,hangarId,quantiteDemandee);
        StockResponseDto responseDto = new StockResponseDto();
        responseDto.setId(stock.getId());
        responseDto.setDateDernierMaj(stock.getDateDernierMaj());
        responseDto.setQuantiteDisponible(stock.getQuantiteDisponible());
        responseDto.setSeuilAlerte(stock.getSeuilAlerte());
        responseDto.setHangar(stock.getHangar().getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

}
