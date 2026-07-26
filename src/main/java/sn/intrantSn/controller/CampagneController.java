package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.Campagne;
import sn.intrantSn.service.CampagneService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/campagnes")
public class CampagneController {
    private final CampagneService campagneService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<Campagne>nouvelleCampagne(@RequestBody @Valid Campagne campagne){
        Campagne nouvelleCampagne= campagneService.creerCampagne(
                campagne.getLibelle(),
                campagne.getDateDebut()
        );
        return ResponseEntity.ok(nouvelleCampagne);
    }
}
