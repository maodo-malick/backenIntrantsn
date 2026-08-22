package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.dto.BaremeQuotaDto;
import sn.intrantSn.entity.dto.BaremeQuotaResponseDto;
import sn.intrantSn.entity.dto.CampagneResponseDto;
import sn.intrantSn.exception.BaremeDejaExistantException;
import sn.intrantSn.repository.BaremeQuotaRepository;
import sn.intrantSn.service.BaremeQuotaService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/baremes")
public class BaremeQuotaController {
    private final BaremeQuotaService baremeQuotaService;
    private final BaremeQuotaRepository baremeQuotaRepository;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<BaremeQuotaResponseDto> nouveauBareme(@RequestBody @Valid BaremeQuotaDto baremeQuotaDto){
        BaremeQuota newBareme = baremeQuotaService.creerBareme2(
                baremeQuotaDto.getTypeIntrantId(),
                baremeQuotaDto.getCulturePrincipale(),
                baremeQuotaDto.getCampagneId(),
                baremeQuotaDto.getQuantiteParHectare(),
                baremeQuotaDto.getPrixUnitaire()

        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(newBareme));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<List<BaremeQuotaResponseDto>>listerBaremes(){
        List<BaremeQuota> baremes  = baremeQuotaRepository.findAll();
        List<BaremeQuotaResponseDto> baremeQuotaResponseDtos = baremes.stream().map(this::toDto).toList();
        return ResponseEntity.ok(baremeQuotaResponseDtos);
    }
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaremeQuotaResponseDto> modifierBareme(
            @PathVariable Long id, @RequestBody @Valid BaremeQuota donnees) {
        BaremeQuota bareme = baremeQuotaRepository.findById(id)
                .orElseThrow(() -> new BaremeDejaExistantException("Barème introuvable"));
        bareme.setCulturePrincipale(donnees.getCulturePrincipale());
        bareme.setQuantiteParHectare(donnees.getQuantiteParHectare());
        bareme.setPrixUnitaire(donnees.getPrixUnitaire());
        return ResponseEntity.ok(toDto(baremeQuotaRepository.save(bareme)));
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> supprimerBareme(@PathVariable Long id) {
        baremeQuotaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private BaremeQuotaResponseDto toDto(BaremeQuota bareme) {
        BaremeQuotaResponseDto dto = new BaremeQuotaResponseDto();
        dto.setId(bareme.getId());
        dto.setTypeIntrantLibelle(bareme.getTypeIntrant().getLibelle());
        dto.setCulturePrincipale(bareme.getCulturePrincipale());
        dto.setCampagneLibelle(bareme.getCampagne().getLibelle());
        dto.setQuantiteParHectare(bareme.getQuantiteParHectare());
        dto.setPrixUnitaire(bareme.getPrixUnitaire());
        return dto;
    }
}
