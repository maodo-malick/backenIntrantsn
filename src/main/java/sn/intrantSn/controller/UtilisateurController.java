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
import sn.intrantSn.entity.dto.UtilisateurResponseDto;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.service.UtilisateurService;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {
    private final UtilisateurService utilisateurService;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurResponseDto> creerUtilisateur(@RequestBody @Valid Utilisateur utilisateur){
        Utilisateur utilisateurCree = utilisateurService.creerUtilisateur(utilisateur);
        UtilisateurResponseDto responseDto = new UtilisateurResponseDto();
        responseDto.setId(utilisateurCree.getId());
        responseDto.setNom(utilisateurCree.getNom());
        responseDto.setPrenom(utilisateurCree.getPrenom());
        responseDto.setEmail(utilisateurCree.getEmail());
        responseDto.setTelephone(utilisateurCree.getTelephone());
        responseDto.setRole(utilisateurCree.getRole());
        responseDto.setStatut(utilisateurCree.getStatut());
        responseDto.setMatricule(utilisateurCree.getMatricule());
        responseDto.setRegion(utilisateurCree.getRegion());
        responseDto.setDateAjout(utilisateurCree.getDateAjout());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

}
