package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.ReceptionIntrantResponseDto;
import sn.intrantSn.entity.ReceptionIntrant;
import sn.intrantSn.exception.HangarNotAssigned;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.HangarRepository;
import sn.intrantSn.repository.UtilisateurRepository;
import sn.intrantSn.service.ReceptionIntrantService;

@RestController
@RequestMapping("/api/receptions")
@RequiredArgsConstructor
public class ReceptionIntrantController {
    private final ReceptionIntrantService receptionIntrantService;
    private final UtilisateurRepository utilisateurRepository;
    private final HangarRepository hangarRepository;

    @PostMapping
    @PreAuthorize("hasAnyRole('GESTIONNAIRE')")
    public ResponseEntity<ReceptionIntrantResponseDto>receptionnerIntrant(@RequestBody @Valid ReceptionIntrant receptionIntrant, Authentication authentication){
        String email = authentication.getName();
        Utilisateur gestionnaire = utilisateurRepository.findByEmail(email)
                .orElseThrow(()-> new UtilisateurNotFoundException("Il n'existe pas d'utilisateur avec ce email"));
        Hangar hangar = hangarRepository.findByGestionnaireId(gestionnaire.getId())
                .orElseThrow(()-> new HangarNotAssigned("Désolé mais cet utilisateur n'a pas été designer comme gestionnaire de hangar"));
        receptionIntrant.setHangar(hangar);
         ReceptionIntrant reception = receptionIntrantService.enregistrerReception(receptionIntrant);
         ReceptionIntrantResponseDto responseDto = new ReceptionIntrantResponseDto();
         responseDto.setTypeIntrant(reception.getTypeIntrant().getId());
         responseDto.setQuantiteRecue(reception.getQuantiteRecue());
         responseDto.setReferenceLivraison(reception.getReferenceLivraison());
         responseDto.setHangar(hangar.getId());
         responseDto.setDateReception(reception.getDateReception());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);

    }
}
