package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.TransfertStock;
import sn.intrantSn.service.TransfertStockService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transferts")
public class TransfertStockController {

    private final TransfertStockService transfertStockService;

    @PostMapping("/initier")
    @PreAuthorize("hasAnyRole('DRDR')")
    public ResponseEntity<TransfertStock> initier(
            @RequestParam Long hangarSourceId,
            @RequestParam Long hangarDestinationId,
            @RequestParam Long typeIntrantId,
            @RequestParam Double quantite) {
        return ResponseEntity.ok(transfertStockService.initierTransfert(hangarSourceId, hangarDestinationId, typeIntrantId, quantite));
    }

    @PostMapping("/{id}/valider-source")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<TransfertStock> validerSource(@PathVariable Long id) {
        return ResponseEntity.ok(transfertStockService.validerTransfertSource(id));
    }

    @PostMapping("/{id}/confirmer-reception")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<TransfertStock> confirmerReception(@PathVariable Long id) {
        return ResponseEntity.ok(transfertStockService.confirmerReceptionTransfert(id));
    }
}