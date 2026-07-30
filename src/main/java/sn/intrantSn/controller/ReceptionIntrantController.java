package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.dto.ReceptionIntrantResponseDto;
import sn.intrantSn.entity.ReceptionIntrant;
import sn.intrantSn.service.ReceptionIntrantService;

@RestController
@RequestMapping("/api/receptions")
@RequiredArgsConstructor
public class ReceptionIntrantController {
    private final ReceptionIntrantService receptionIntrantService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE')")
    public ResponseEntity<ReceptionIntrantResponseDto>receptionnerIntrant(@RequestBody @Valid ReceptionIntrant receptionIntrant){
         ReceptionIntrant reception = receptionIntrantService.enregistrerReception(receptionIntrant);
         ReceptionIntrantResponseDto responseDto = new ReceptionIntrantResponseDto();
         responseDto.setTypeIntrant(reception.getTypeIntrant().getId());
         responseDto.setQuantiteRecue(reception.getQuantiteRecue());
         responseDto.setReferenceLivraison(reception.getReferenceLivraison());
         responseDto.setHangar(reception.getHangar().getId());
         responseDto.setDateReception(reception.getDateReception());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);

    }
}
