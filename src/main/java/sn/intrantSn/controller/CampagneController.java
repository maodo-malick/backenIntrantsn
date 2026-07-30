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
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.entity.dto.CampagneDto;
import sn.intrantSn.entity.dto.CampagneResponseDto;
import sn.intrantSn.service.CampagneService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/campagnes")
public class CampagneController {
    private final CampagneService campagneService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<CampagneResponseDto> nouvelleCampagne(@RequestBody @Valid CampagneDto campagneDto){
        Campagne nouvelleCampagne = campagneService.creerCampagne(
                campagneDto.getLibelle(),
                campagneDto.getDateDebut()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(nouvelleCampagne));
    }

    private CampagneResponseDto toDto(Campagne campagne) {
        CampagneResponseDto dto = new CampagneResponseDto();
        dto.setId(campagne.getId());
        dto.setLibelle(campagne.getLibelle());
        dto.setDateDebut(campagne.getDateDebut());
        dto.setQuotasGeneres(campagne.isQuotasGeneres());
        return dto;
    }
}