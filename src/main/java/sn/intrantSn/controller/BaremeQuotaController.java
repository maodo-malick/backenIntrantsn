package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.entity.dto.BaremeQuotaDto;
import sn.intrantSn.entity.dto.BaremeQuotaResponseDto;
import sn.intrantSn.service.BaremeQuotaService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/baremes")
public class BaremeQuotaController {
    private final BaremeQuotaService baremeQuotaService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<BaremeQuotaResponseDto> nouveauBareme(@RequestBody @Valid BaremeQuotaDto baremeQuotaDto){
        BaremeQuota newBareme = baremeQuotaService.creerBareme(
                baremeQuotaDto.getTypeIntrantId(),
                baremeQuotaDto.getCulturePrincipale(),
                baremeQuotaDto.getCampagneId(),
                baremeQuotaDto.getQuantiteParHectare()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(newBareme));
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
