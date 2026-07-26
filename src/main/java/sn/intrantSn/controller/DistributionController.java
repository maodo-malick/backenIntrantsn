package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.DistributionResponseDto;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.repository.DistributionRepository;
import sn.intrantSn.service.DistributionService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/distributions")
@RequiredArgsConstructor
public class DistributionController {

    private final DistributionService distributionService;
    private final DistributionRepository distributionRepository;

    @PostMapping("/initier")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE','DISTRIBUTEUR','ADMIN')")
    public ResponseEntity<String> initierDistribution(@RequestBody @Valid Distribution distribution) {
        String reference = distributionService.initierDistribution(distribution);
        return ResponseEntity.ok(reference);
    }
    @PostMapping
    public ResponseEntity<DistributionResponseDto> enregistrerDistribution(@RequestBody @Valid Distribution distribution) {

            Distribution nouvelleDistribution = distributionService.enregistrerDistribution(distribution);
            DistributionResponseDto responseDto = new DistributionResponseDto();
            responseDto.setNumeroBon(nouvelleDistribution.getNumeroBon());
            responseDto.setAgriculteur(nouvelleDistribution.getAgriculteur().getNom()+" "+nouvelleDistribution.getAgriculteur().getPrenom());
            responseDto.setTypeIntrant(nouvelleDistribution.getTypeIntrant().getDescription());
            responseDto.setQuotaAllocation(nouvelleDistribution.getQuotaAllocation().getQuantiteAllouee());
            responseDto.setQuantiteDistribuee(nouvelleDistribution.getQuantiteDistribuee());
            responseDto.setHangar(nouvelleDistribution.getAgriculteur().getHangar().getNomHangar());
            responseDto.setEmetteurDistribution(nouvelleDistribution.getUtilisateur().getNom() + " " +nouvelleDistribution.getUtilisateur().getPrenom());
            responseDto.setDateDistribution(nouvelleDistribution.getDateDistribution());
            return  ResponseEntity.ok(responseDto);

        }
    @PostMapping("/confirmer")
    public ResponseEntity<DistributionResponseDto> confirmerDistribution(
            @RequestParam String reference,
            @RequestParam String code) {

        Distribution distribution = distributionService.confirmerDistribution(reference, code);

        DistributionResponseDto responseDto = new DistributionResponseDto();
        responseDto.setNumeroBon(distribution.getNumeroBon());
        responseDto.setAgriculteur(distribution.getAgriculteur().getNom() + " " + distribution.getAgriculteur().getId());
        responseDto.setTypeIntrant(distribution.getTypeIntrant().getDescription());
        responseDto.setQuantiteDistribuee(distribution.getQuantiteDistribuee());
        responseDto.setHangar(distribution.getAgriculteur().getHangar().getNomHangar());
        responseDto.setEmetteurDistribution(distribution.getUtilisateur().getNom() + " " + distribution.getUtilisateur().getPrenom());
        responseDto.setDateDistribution(distribution.getDateDistribution());

        return ResponseEntity.ok(responseDto);
    }
    }


