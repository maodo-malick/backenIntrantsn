package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.dto.UtilisateurResponseDto;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.enums.RoleEnum;
import sn.intrantSn.enums.StatutEnum;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.HangarRepository;
import sn.intrantSn.repository.UtilisateurRepository;
import sn.intrantSn.service.UtilisateurService;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {
    private final UtilisateurService utilisateurService;
    private final HangarRepository hangarRepository;
    private final UtilisateurRepository utilisateurRepository;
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
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<Page<UtilisateurResponseDto>> listerUtilisateur(
            @RequestParam(required = false) RoleEnum role,
            Pageable pageable) {

        Page<Utilisateur> utilisateurs = (role != null)
                ? utilisateurRepository.findByRole(role, pageable)
                : utilisateurService.listerUtilisateur(pageable);

        return ResponseEntity.ok(utilisateurs.map(this::toDto));
    }

    @GetMapping("disponibles")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<List<UtilisateurResponseDto>> personnelDisponible(
            @RequestParam RoleEnum role,
            @RequestParam String region) {

        List<Utilisateur> candidats = utilisateurRepository.findByRoleAndRegion(role, region);

        List<Long> deraAssignes = hangarRepository.findAll().stream()
                .flatMap(h -> Stream.of(h.getGestionnaire(), h.getDistributeur()))
                .filter(Objects::nonNull)
                .map(Utilisateur::getId)
                .toList();

        List<UtilisateurResponseDto> disponibles = candidats.stream()
                .filter(u -> !deraAssignes.contains(u.getId()))
                .map(this::toDto)
                .toList();

        return ResponseEntity.ok(disponibles);
    }
    @PatchMapping("{id}/statut")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurResponseDto> changerStatut(
            @PathVariable Long id, @RequestParam StatutEnum statut) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNotFoundException("Utilisateur introuvable"));
        utilisateur.setStatut(statut);
        utilisateurRepository.save(utilisateur);
        return ResponseEntity.ok(toDto(utilisateur));
    }
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurResponseDto> modifierUtilisateur(
            @PathVariable Long id, @RequestBody @Valid Utilisateur donnees) {

        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        utilisateur.setNom(donnees.getNom());
        utilisateur.setPrenom(donnees.getPrenom());
        utilisateur.setEmail(donnees.getEmail());
        utilisateur.setTelephone(donnees.getTelephone());
        utilisateur.setRegion(donnees.getRegion());

        Utilisateur sauvegarde = utilisateurRepository.save(utilisateur);
        return ResponseEntity.ok(toDto(sauvegarde));
    }
   public UtilisateurResponseDto toDto(Utilisateur utilisateur){
        UtilisateurResponseDto utilisateurResponseDto = new UtilisateurResponseDto();
        utilisateurResponseDto.setDateAjout(utilisateur.getDateAjout());
        utilisateurResponseDto.setMatricule(utilisateur.getMatricule());
        utilisateurResponseDto.setEmail(utilisateur.getEmail());
        utilisateurResponseDto.setNom(utilisateur.getNom());
        utilisateurResponseDto.setPrenom(utilisateur.getPrenom());
        utilisateurResponseDto.setRegion(utilisateur.getRegion());
        utilisateurResponseDto.setTelephone(utilisateur.getTelephone());
        utilisateurResponseDto.setRole(utilisateur.getRole());
        utilisateurResponseDto.setId(utilisateur.getId());
        utilisateurResponseDto.setStatut(utilisateur.getStatut());
         return utilisateurResponseDto;
   }
}
