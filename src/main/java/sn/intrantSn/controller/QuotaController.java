package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.dto.BesoinCampagneDto;
import sn.intrantSn.entity.dto.QuotaAllocationDto;
import sn.intrantSn.entity.dto.QuotaAllocationResponseDto;
import sn.intrantSn.entity.dto.QuotaResponseDto;
import sn.intrantSn.exception.CampagneNotFound;
import sn.intrantSn.repository.BaremeQuotaRepository;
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
    private final BaremeQuotaRepository baremeQuotaRepository;
    @PostMapping("/allouer")
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE')")
    public ResponseEntity<QuotaAllocationResponseDto> allouerNouveauQuota(@RequestBody @Valid QuotaAllocationDto dto){
        QuotaAllocation quotaCree = quotaService.allouerQuota(
                dto.getCampagneId(),
                dto.getQuantiteAllouee(),
                dto.getAgriculteurId(),
                dto.getTypeIntrantId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(quotaCree));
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
    @GetMapping("agriculteur/{id}")
    public ResponseEntity<List<QuotaResponseDto>> quotasActifsParAgriculteur(@PathVariable Long id) {
        List<QuotaAllocation> quotas = quotaService.getQuotasActifsParAgriculteur(id);

        List<QuotaResponseDto> dtos = quotas.stream().map(q -> {
            BaremeQuota bareme = baremeQuotaRepository
                    .findByCampagneAndTypeIntrant(q.getCampagne(), q.getTypeIntrant())
                    .orElse(null);

            Double montant = (bareme != null)
                    ? bareme.getPrixUnitaire() * q.getQuantiteAllouee()
                    : null;

            return new QuotaResponseDto(
                    q.getTypeIntrant().getId(),
                    q.getTypeIntrant().getLibelle(),
                    q.getQuantiteAllouee(),
                    q.getTypeIntrant().getUniteMesure(),
                    montant
            );
        }).toList();

        return ResponseEntity.ok(dtos);
    }
    private QuotaAllocationResponseDto toDto(QuotaAllocation quota) {
        QuotaAllocationResponseDto dto = new QuotaAllocationResponseDto();
        dto.setId(quota.getId());
        dto.setAgriculteurNom(quota.getAgriculteur().getNom());
        dto.setTypeIntrantLibelle(quota.getTypeIntrant().getLibelle());
        dto.setCampagneLibelle(quota.getCampagne().getLibelle());
        dto.setQuantiteAllouee(quota.getQuantiteAllouee());

        dto.setActif(quota.isActif());
        return dto;
    }
}
