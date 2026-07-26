package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.dto.RapportGeneralDto;
import sn.intrantSn.entity.dto.RapportHangarDto;
import sn.intrantSn.entity.dto.RapportRegionDto;
import sn.intrantSn.service.RapportService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rapports")
public class RapportController {

    private final RapportService rapportService;

    @GetMapping("/hangar/{hangarId}")
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE','DRDR')")
    public ResponseEntity<RapportHangarDto> rapportHangar(@PathVariable Long hangarId) {
        return ResponseEntity.ok(rapportService.genererRapportHangar(hangarId));
    }
    @GetMapping("/region/{region}")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<RapportRegionDto> rapportRegion(@PathVariable String region) {
        return ResponseEntity.ok(rapportService.genererRapportRegion(region));
    }
    @GetMapping("/general")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RapportGeneralDto> rapportGeneral() {
        return ResponseEntity.ok(rapportService.genererRapportGeneral());
    }
}