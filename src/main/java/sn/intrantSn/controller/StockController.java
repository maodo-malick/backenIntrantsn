package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.ActiviteDto;
import sn.intrantSn.entity.dto.StockHangarDto;
import sn.intrantSn.entity.dto.StockItemDto;
import sn.intrantSn.entity.dto.StockResponseDto;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.repository.*;
import sn.intrantSn.service.ReceptionIntrantService;
import sn.intrantSn.service.StockService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    private final UtilisateurRepository utilisateurRepository;
    private final StockRepository stockRepository;
    private final HangarRepository hangarRepository;
    private final ReceptionIntrantRepository receptionIntrantRepository;
    private final DistributionRepository distributionRepository;
    private final TransfertStockRepository transfertStockRepository;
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
    @GetMapping("mon-hangar")
    @PreAuthorize("hasRole('GESTIONNAIRE')")
    public ResponseEntity<StockHangarDto> stockMonHangar(Authentication authentication) {
        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Hangar hangar = hangarRepository.findByGestionnaireId(utilisateur.getId())
                .orElseThrow(() -> new RuntimeException("Aucun hangar assigné."));

        List<Stock> stocks = stockRepository.findByHangarId(hangar.getId());
        Double quantiteTotale = stocks.stream().mapToDouble(Stock::getQuantiteDisponible).sum();
        List<StockItemDto> stockItems = stocks.stream()
                .map(s -> new StockItemDto(
                        s.getTypeIntrant().getLibelle(),
                        s.getQuantiteDisponible(),
                        s.getSeuilAlerte()))
                .toList();

        List<ActiviteDto> activites = new ArrayList<>();

        receptionIntrantRepository.findTop5ByHangarIdOrderByDateReceptionDesc(hangar.getId())
                .forEach(r -> activites.add(new ActiviteDto(
                        "RECEPTION",
                        "Réception de " + r.getQuantiteRecue() + " " + r.getTypeIntrant().getLibelle(),
                        r.getDateReception())));

        distributionRepository.findTop5ByAgriculteurHangarIdOrderByDateDistributionDesc(hangar.getId())
                .forEach(d -> activites.add(new ActiviteDto(
                        "DISTRIBUTION",
                        "Distribution à " + d.getAgriculteur().getNom(),
                        d.getDateDistribution())));

        transfertStockRepository.findTop5ByHangarSourceIdOrHangarDestinationIdOrderByDateTransfertDesc(
                        hangar.getId(), hangar.getId())
                .forEach(t -> {
                    boolean estSource = t.getHangarSource().getId().equals(hangar.getId());
                    String desc = estSource
                            ? "Transfert envoyé vers " + t.getHangarDestination().getNomHangar()
                            : "Transfert reçu de " + t.getHangarSource().getNomHangar();
                    activites.add(new ActiviteDto("TRANSFERT", desc, t.getDateTransfert()));
                });

        activites.sort(Comparator.comparing(ActiviteDto::getDate).reversed());
        List<ActiviteDto> top10 = activites.stream().limit(10).toList();
        StockHangarDto dto = new StockHangarDto(
                hangar.getId(),
                hangar.getNomHangar(),
                hangar.getCapaciteStockage(),
                quantiteTotale,
                stockItems,
                top10
        );
        return ResponseEntity.ok(dto);
    }

}
