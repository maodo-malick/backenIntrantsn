package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.dto.AgriculteurResponseDto;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.repository.AgriculteurRepository;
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
        AgriculteurResponseDto responseDto = new AgriculteurResponseDto();
        responseDto.setSurfaceExploite(agriculteurCree.getSurfaceExploite());
        responseDto.setId(agriculteurCree.getId());
        responseDto.setDateEnrolement(agriculteurCree.getDateEnrolement());
        responseDto.setPrenom(agriculteurCree.getPrenom());
        responseDto.setNom(agriculteurCree.getNom());
        responseDto.setCulturePrincipale(agriculteurCree.getCulturePrincipale());
        responseDto.setDepartement(agriculteurCree.getDepartement());
        responseDto.setCommune(agriculteurCree.getCommune());
        responseDto.setRegion(agriculteurCree.getRegion());
        responseDto.setId(agriculteurCree.getId());
        responseDto.setTelephone(agriculteurCree.getTelephone());
       return ResponseEntity.ok(responseDto);
    }
    @GetMapping("region/{region}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR')")
    public ResponseEntity<List<Agriculteur>> listerParRegion(@PathVariable String region){
        return ResponseEntity.ok(agriculteurService.listerParRegion(region));
    }
    @PutMapping("{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto> modifierAgriculteur(@PathVariable Long id, @RequestBody Agriculteur agriculteur) {
        Agriculteur modifie = agriculteurService.modifierAgriculteur(id, agriculteur);
        AgriculteurResponseDto dto = new AgriculteurResponseDto();
        dto.setId(modifie.getId());
        dto.setNom(modifie.getNom());
        dto.setPrenom(modifie.getPrenom());
        dto.setTelephone(modifie.getTelephone());
        dto.setRegion(modifie.getRegion());
        dto.setDepartement(modifie.getDepartement());
        dto.setCommune(modifie.getCommune());
        dto.setSurfaceExploite(modifie.getSurfaceExploite());
        dto.setCulturePrincipale(modifie.getCulturePrincipale());
        dto.setDateEnrolement(modifie.getDateEnrolement());
        return ResponseEntity.ok(dto);
    }
}
