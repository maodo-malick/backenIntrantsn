package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.dto.CampagneDto;
import sn.intrantSn.entity.dto.CampagneResponseDto;
import sn.intrantSn.repository.CampagneRepository;
import sn.intrantSn.service.CampagneService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/campagnes")
public class CampagneController {
    private final CampagneService campagneService;
    private final CampagneRepository campagneRepository;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<CampagneResponseDto> nouvelleCampagne(@RequestBody @Valid CampagneDto campagneDto){
        Campagne nouvelleCampagne = campagneService.creerCampagne(
                campagneDto.getLibelle(),
                campagneDto.getDateDebut()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(nouvelleCampagne));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<List<CampagneResponseDto>> listerCampagnes() {
        List<Campagne> campagnes = campagneRepository.findAll();
        List<CampagneResponseDto> dtos = campagnes.stream().map(this::toDto).toList();
        return ResponseEntity.ok(dtos);
    }

    private CampagneResponseDto toDto(Campagne campagne) {
        CampagneResponseDto dto = new CampagneResponseDto();
        dto.setId(campagne.getId());
        dto.setLibelle(campagne.getLibelle());
        dto.setDateDebut(campagne.getDateDebut());
        dto.setQuotasGeneres(campagne.isQuotasGeneres());
        dto.setStatut(campagne.getStatut());
        return dto;
    }
}