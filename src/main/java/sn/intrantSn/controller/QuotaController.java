package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.service.QuotaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quotas")
public class QuotaController {
    private final QuotaService quotaService;
    @PostMapping("/allouer")
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE')")
    public ResponseEntity<QuotaAllocation>allouerNouveauQuota(@RequestBody @Valid QuotaAllocation quotaAllocation){
        QuotaAllocation quotaCree = quotaService.allouerQuota(
                quotaAllocation.getCampagneAgricole(),
                quotaAllocation.getQuantiteAllouee(),
                quotaAllocation.getAgriculteur().getId(),
                quotaAllocation.getTypeIntrant().getId()
        );
        return ResponseEntity.ok(quotaAllocation);
    }

}
