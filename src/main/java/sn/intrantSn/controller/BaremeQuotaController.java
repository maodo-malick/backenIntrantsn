package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.BaremeQuota;
import sn.intrantSn.service.BaremeQuotaService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/baremes")
public class BaremeQuotaController {
    private final BaremeQuotaService baremeQuotaService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<BaremeQuota> nouveauBareme(@RequestBody @Valid BaremeQuota baremeQuota){
        BaremeQuota newBareme = baremeQuotaService.creerBareme(
                baremeQuota.getTypeIntrant().getId(),
                baremeQuota.getCulturePrincipale(),
                baremeQuota.getCampagne().getId(),
                baremeQuota.getQuantiteParHectare()
        );
        return ResponseEntity.ok(newBareme);
    }
}
