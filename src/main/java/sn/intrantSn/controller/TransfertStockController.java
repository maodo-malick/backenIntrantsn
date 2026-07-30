package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.TransfertStock;
import sn.intrantSn.entity.dto.TransfertStockResponseDto;
import sn.intrantSn.service.TransfertStockService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transferts")
public class TransfertStockController {

    private final TransfertStockService transfertStockService;

    @PostMapping("/initier")
    @PreAuthorize("hasAnyRole('DRDR')")
    public ResponseEntity<TransfertStockResponseDto> initier(
            @RequestParam Long hangarSourceId,
            @RequestParam Long hangarDestinationId,
            @RequestParam Long typeIntrantId,
            @RequestParam Double quantite) {
        return ResponseEntity.ok(toDto(transfertStockService.initierTransfert(hangarSourceId, hangarDestinationId, typeIntrantId, quantite)));
    }

    @PostMapping("/{id}/valider-source")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<TransfertStockResponseDto> validerSource(@PathVariable Long id) {
        return ResponseEntity.ok(toDto(transfertStockService.validerTransfertSource(id)));
    }

    @PostMapping("/{id}/confirmer-reception")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<TransfertStockResponseDto> confirmerReception(@PathVariable Long id) {
        return ResponseEntity.ok(toDto(transfertStockService.confirmerReceptionTransfert(id)));
    }

    private TransfertStockResponseDto toDto(TransfertStock t) {
        TransfertStockResponseDto dto = new TransfertStockResponseDto();
        dto.setId(t.getId());
        dto.setHangarSourceNom(t.getHangarSource().getNomHangar());
        dto.setHangarDestinationNom(t.getHangarDestination().getNomHangar());
        dto.setTypeIntrantLibelle(t.getTypeIntrant().getLibelle());
        dto.setQuantiteTransferee(t.getQuantiteTransferee());
        dto.setDateTransfert(t.getDateTransfert());
        dto.setStatut(t.getStatutTransfertEnum());
        return dto;
    }
}