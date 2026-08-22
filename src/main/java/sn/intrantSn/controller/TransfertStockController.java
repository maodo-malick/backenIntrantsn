package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.TransfertStock;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.TransfertStockResponseDto;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.HangarRepository;
import sn.intrantSn.repository.TransfertStockRepository;
import sn.intrantSn.repository.UtilisateurRepository;
import sn.intrantSn.service.TransfertStockService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transferts")
public class TransfertStockController {

    private final TransfertStockService transfertStockService;
    private final UtilisateurRepository utilisateurRepository;
    private final HangarRepository hangarRepository;
    private final TransfertStockRepository transfertStockRepository;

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
    @PostMapping("/{id}/rejeter")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<TransfertStockResponseDto> rejeter(@PathVariable Long id) {
        return ResponseEntity.ok(toDto(transfertStockService.rejeterTransfert(id)));
    }

    @GetMapping("/mon-hangar")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<List<TransfertStockResponseDto>> mesTransferts(Authentication authentication) {
        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UtilisateurNotFoundException("Utilisateur introuvable"));

        Hangar hangar = hangarRepository.findByGestionnaireId(utilisateur.getId())
                .orElseThrow(() -> new UtilisateurNotFoundException("Aucun hangar assigné."));

        List<TransfertStock> transferts = transfertStockRepository
                .findByHangarSourceIdOrHangarDestinationIdOrderByDateTransfertDesc(hangar.getId(), hangar.getId());

        return ResponseEntity.ok(transferts.stream().map(this::toDto).toList());
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('DRDR')")
    public ResponseEntity<List<TransfertStockResponseDto>> getTransfertInitierParDrdr(Authentication authentication) {
        List<TransfertStock> transfertStocks = transfertStockService.getTransfertsInitierParDrdr(authentication.getName());
        List <TransfertStockResponseDto>dtos = transfertStocks.stream().map(this::toDto).toList();
        return ResponseEntity.ok(dtos);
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