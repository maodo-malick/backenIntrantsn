package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.dto.BesoinCampagneDto;
import sn.intrantSn.exception.CampagneNotFound;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.repository.QuotaAllocationRepository;
import sn.intrantSn.service.GenerationQuotaBatchService;
import sn.intrantSn.service.QuotaService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quotas")
public class QuotaController {
    private final QuotaService quotaService;
    private final CampagneRepository campagneRepository;
    private final QuotaAllocationRepository quotaAllocationRepository;
    private final GenerationQuotaBatchService quotaBatchService;
    @PostMapping("/allouer")
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE')")
    public ResponseEntity<QuotaAllocation>allouerNouveauQuota(@RequestBody @Valid QuotaAllocation quotaAllocation){
        QuotaAllocation quotaCree = quotaService.allouerQuota(
                quotaAllocation.getCampagne().getId(),
                quotaAllocation.getQuantiteAllouee(),
                quotaAllocation.getAgriculteur().getId(),
                quotaAllocation.getTypeIntrant().getId()
        );
        return ResponseEntity.ok(quotaCree);
    }
    @PostMapping("/generer/{campagneId}")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<String> genererQuotasManuel(@PathVariable Long campagneId) {
        Campagne campagne = campagneRepository.findById(campagneId)
                .orElseThrow(() -> new CampagneNotFound("Campagne introuvable"));
        quotaBatchService.genererQuotasPourCampagne(campagne);
        return ResponseEntity.ok("Génération relancée pour la campagne " + campagneId);
    }
    @GetMapping("/besoins/{campagneId}")
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE','DRDR')")
    public ResponseEntity<List<BesoinCampagneDto>> besoinsCampagne(@PathVariable Long campagneId) {
        return ResponseEntity.ok(quotaAllocationRepository.calculerBesoinsParTypeIntrant(campagneId));
    }

}
