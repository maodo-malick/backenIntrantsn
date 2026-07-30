package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.HangarResponseDto;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.dto.UtilisateurResponseDto;
import sn.intrantSn.service.HangarService;

import java.util.List;

@RestController
@RequestMapping("/api/hangars")
@RequiredArgsConstructor
public class HangarController {
    private final HangarService hangarService;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
   public ResponseEntity<HangarResponseDto>creerHangar(@RequestBody @Valid Hangar hangar){
        Hangar hangarCree = hangarService.creerHangar(hangar);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(hangarCree));
    }
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<HangarResponseDto>> listerHangars(Pageable pageable){
        return ResponseEntity.ok(hangarService.listerHangars(pageable).map(this::toDto));
    }
    @GetMapping("region/{region}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<HangarResponseDto>> listerHangars(@PathVariable String region, Pageable pageable){
        return ResponseEntity.ok(hangarService.listerParRegion(region,pageable).map(this::toDto));
    }
    @GetMapping("{id}")
    public ResponseEntity<HangarResponseDto> getHangarById(@PathVariable Long id){
        return ResponseEntity.ok(toDto(hangarService.getHangarById(id)));
    }
    @PatchMapping("{id}/desactiver")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HangarResponseDto> desactiverHangar(@PathVariable Long id){
        return ResponseEntity.ok(toDto(hangarService.desactiverHangar(id)));
    }
    @PutMapping("/{hangarId}/gestionnaire/{utilisateurId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HangarResponseDto> assignerGestionnaire(@PathVariable Long hangarId, @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(toDto(hangarService.assignerGestionnaire(hangarId, utilisateurId)));
    }
    private HangarResponseDto toDto(Hangar hangar) {
        HangarResponseDto dto = new HangarResponseDto();
        dto.setId(hangar.getId());
        dto.setCodeHangar(hangar.getCodeHangar());
        dto.setNomHangar(hangar.getNomHangar());
        dto.setRegion(hangar.getRegion());
        dto.setCapaciteStockage(hangar.getCapaciteStockage());
        dto.setCommune(hangar.getCommune());
        dto.setDepartement(hangar.getDepartement());
        dto.setAdresse(hangar.getAdresse());
        dto.setActif(hangar.isActif());

        if (hangar.getGestionnaire() != null) {
            UtilisateurResponseDto gestionnaireDto = new UtilisateurResponseDto();
            gestionnaireDto.setId(hangar.getGestionnaire().getId());
            gestionnaireDto.setNom(hangar.getGestionnaire().getNom());
            gestionnaireDto.setPrenom(hangar.getGestionnaire().getPrenom());
            gestionnaireDto.setEmail(hangar.getGestionnaire().getEmail());
            gestionnaireDto.setTelephone(hangar.getGestionnaire().getTelephone());
            gestionnaireDto.setRole(hangar.getGestionnaire().getRole());
            gestionnaireDto.setStatut(hangar.getGestionnaire().getStatut());
            gestionnaireDto.setMatricule(hangar.getGestionnaire().getMatricule());
            gestionnaireDto.setRegion(hangar.getGestionnaire().getRegion());
            gestionnaireDto.setDateAjout(hangar.getGestionnaire().getDateAjout());
            dto.setGestionnaire(gestionnaireDto);
        }
        return dto;
    }
}
