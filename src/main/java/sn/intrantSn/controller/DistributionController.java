package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.dto.DistributionResponseDto;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.service.DistributionService;

@RestController
@RequestMapping("/api/distributions")
@RequiredArgsConstructor
public class DistributionController {

    private final DistributionService distributionService;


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
    }

