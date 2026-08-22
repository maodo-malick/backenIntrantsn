package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.AgriculteurResponseDto;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.exception.AgriculteurNotFound;
import sn.intrantSn.exception.HangarNotAssigned;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.AgriculteurRepository;
import sn.intrantSn.repository.HangarRepository;
import sn.intrantSn.repository.UtilisateurRepository;
import sn.intrantSn.service.AgriculteurService;

import java.util.List;

@RestController
@RequestMapping("/api/agriculteurs")
@RequiredArgsConstructor
public class AgriculteurController {
    private final AgriculteurService agriculteurService;
    private final UtilisateurRepository utilisateurRepository;
    private final HangarRepository hangarRepository;
    private final AgriculteurRepository agriculteurRepository;

    @PostMapping
    @PreAuthorize("hasAnyRole('GESTIONNAIRE', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto>enrollerAgriculteur(@RequestBody @Valid Agriculteur agriculteur, Authentication authentication){
        String email= authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(()-> new UtilisateurNotFoundException("Aucun utilisateur avec cet email"));
        Hangar hangar = hangarRepository.findByDistributeurId(utilisateur.getId())
                .orElseThrow(()-> new HangarNotAssigned("Aucun hangar assigné à ce distributeur."));
        agriculteur.setHangar(hangar);
        Agriculteur agriculteurCree = agriculteurService.enrollerAgriculteur(agriculteur);

        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(agriculteurCree));
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto> modifierAgriculteur(@PathVariable Long id, @RequestBody Agriculteur agriculteur) {
        Agriculteur modifie = agriculteurService.modifierAgriculteur(id, agriculteur);

        return ResponseEntity.ok(toDto(modifie));
    }
    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE', 'DISTRIBUTEUR')")
    public ResponseEntity<AgriculteurResponseDto>detailAgriculteur(@PathVariable Long id ){
        Agriculteur agriculteur = agriculteurRepository.findById(id)
                .orElseThrow(()-> new AgriculteurNotFound("Les details de cette agriculteur ne sont pas disponible"));
        return ResponseEntity.ok(toDto(agriculteur));
    }

    @GetMapping("region/{region}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DRDR')")
    public ResponseEntity<Page<AgriculteurResponseDto>> listerParRegion(@PathVariable String region, Pageable pageable){
     return ResponseEntity.ok(agriculteurService.listerParRegion(region,pageable).map(this::toDto));
    }
    @GetMapping("recherche")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISTRIBUTEUR','GESTIONNAIRE','DRDR')")
    public ResponseEntity<AgriculteurResponseDto> rechercherParCni(
            @RequestParam String numeroNational,
            Authentication authentication) {
        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        Agriculteur agriculteur = agriculteurService.rechercherParCni(numeroNational, utilisateur.getRegion());
        return ResponseEntity.ok(toDto(agriculteur));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DRDR', 'GESTIONNAIRE', 'DISTRIBUTEUR')")
    public ResponseEntity<Page<AgriculteurResponseDto>> listerAgriculteurs(
            Pageable pageable,
            Authentication authentication) {

        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Page<Agriculteur> agriculteurs;

        switch (utilisateur.getRole()) {
            case DISTRIBUTEUR -> {
                Hangar hangar = hangarRepository.findByDistributeurId(utilisateur.getId())
                        .orElseThrow(() -> new HangarNotAssigned("Aucun hangar assigné."));
                agriculteurs = agriculteurRepository.findByHangarId(hangar.getId(), pageable);
            }
            case GESTIONNAIRE -> {
                Hangar hangar = hangarRepository.findByGestionnaireId(utilisateur.getId())
                        .orElseThrow(() -> new HangarNotAssigned("Aucun hangar assigné."));
                agriculteurs = agriculteurRepository.findByHangarId(hangar.getId(), pageable);
            }
            case DRDR -> agriculteurs = agriculteurRepository.findByRegion(utilisateur.getRegion(), pageable);
            case ADMIN -> agriculteurs = agriculteurRepository.findAll(pageable);
            default -> throw new RuntimeException("Rôle non autorisé.");
        }

        Page<AgriculteurResponseDto> dtos = agriculteurs.map(this::toDto);
        return ResponseEntity.ok(dtos);
    }


    private AgriculteurResponseDto toDto(Agriculteur a) {
        AgriculteurResponseDto dto = new AgriculteurResponseDto();
        dto.setId(a.getId());
        dto.setNom(a.getNom());
        dto.setPrenom(a.getPrenom());
        dto.setTelephone(a.getTelephone());
        dto.setRegion(a.getRegion());
        dto.setDepartement(a.getDepartement());
        dto.setCommune(a.getCommune());
        dto.setSurfaceExploite(a.getSurfaceExploite());
        dto.setCulturePrincipale(a.getCulturePrincipale());
        dto.setDateEnrolement(a.getDateEnrolement());
        return dto;
    }
}
