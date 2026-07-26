package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.HangarResponseDto;
import sn.intrantSn.entity.Hangar;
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
        HangarResponseDto responseDto = new HangarResponseDto();
        responseDto.setId(hangarCree.getId());
        responseDto.setCodeHangar(hangarCree.getCodeHangar());
        responseDto.setNomHangar(hangarCree.getNomHangar());
        responseDto.setRegion(hangarCree.getRegion());
        responseDto.setCapaciteStockage(hangarCree.getCapaciteStockage());
        responseDto.setCommune(hangarCree.getCommune());
        responseDto.setDepartement(hangarCree.getDepartement());
        responseDto.setAdresse(hangarCree.getAdresse());
        responseDto.setActif(hangarCree.isActif());
        return ResponseEntity.ok(responseDto);
    }
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Hangar>>listerHangars(){
        return ResponseEntity.ok(hangarService.listerHangars());
    }
    @GetMapping("{id}")
     public ResponseEntity<Hangar>getHangarById(@PathVariable Long id){
        return ResponseEntity.ok(hangarService.getHangarById(id));
    }
    @PatchMapping("{id}/desactiver")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Hangar>desactiverHangar( @PathVariable Long id){
           return ResponseEntity.ok(hangarService.desactiverHangar(id));
    }
    @PutMapping("/{hangarId}/gestionnaire/{utilisateurId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Hangar> assignerGestionnaire(@PathVariable Long hangarId, @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(hangarService.assignerGestionnaire(hangarId, utilisateurId));
    }
}
