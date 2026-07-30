package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.AgriculteurResponseDto;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.service.AgriculteurService;

import java.util.List;

@RestController
@RequestMapping("/api/agriculteurs")
@RequiredArgsConstructor
public class AgriculteurController {
    private final AgriculteurService agriculteurService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto>enrollerAgriculteur(@RequestBody @Valid Agriculteur agriculteur){
        Agriculteur agriculteurCree = agriculteurService.enrollerAgriculteur(agriculteur);

        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(agriculteurCree));
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto> modifierAgriculteur(@PathVariable Long id, @RequestBody Agriculteur agriculteur) {
        Agriculteur modifie = agriculteurService.modifierAgriculteur(id, agriculteur);

        return ResponseEntity.ok(toDto(modifie));
    }
    @GetMapping("region/{region}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR')")
    public ResponseEntity<Page<AgriculteurResponseDto>> listerParRegion(@PathVariable String region, Pageable pageable){
     return ResponseEntity.ok(agriculteurService.listerParRegion(region,pageable).map(this::toDto));
    }

    private AgriculteurResponseDto toDto(Agriculteur a) {
        AgriculteurResponseDto dto = new AgriculteurResponseDto();
        dto.setId(a.getId());
        dto.setNom(a.getNom());
        dto.setPrenom(a.getPrenom());
        dto.setTelephone(a.getTelephone());
        dto.setRegion(a.getRegion());
        dto.setDepartement(a.getDepartement());
        dto.setCommune(a.getCommune());
        dto.setSurfaceExploite(a.getSurfaceExploite());
        dto.setCulturePrincipale(a.getCulturePrincipale());
        dto.setDateEnrolement(a.getDateEnrolement());
        return dto;
    }
}
