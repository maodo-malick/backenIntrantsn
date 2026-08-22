package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.exception.TypeIntrantInexistant;
import sn.intrantSn.repository.TypeIntrantRepository;
import sn.intrantSn.service.TypeIntrantService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/type-intrants")
@RequiredArgsConstructor
public class TypeIntrantController {
    private final TypeIntrantService typeIntrantService;
    private final TypeIntrantRepository typeIntrantRepository;
    @PostMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TypeIntrant>ajouterTypeIntrant(@RequestBody @Valid TypeIntrant typeIntrant){
        TypeIntrant typeIntrantCree = typeIntrantService.creerTypeIntrant(typeIntrant);
        return ResponseEntity.status(HttpStatus.CREATED).body(typeIntrantCree);
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','GESTIONNAIRE','DRDR')")
    public ResponseEntity<Page<TypeIntrant>>listeTypeIntrant(Pageable pageable){
        return ResponseEntity.ok( typeIntrantService.listerTypeIntrants(pageable));
    }
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TypeIntrant> modifierTypeIntrant(
            @PathVariable Long id, @RequestBody @Valid TypeIntrant donnees) {
        TypeIntrant type = typeIntrantRepository.findById(id)
                .orElseThrow(() -> new TypeIntrantInexistant("Type d'intrant introuvable"));
        type.setLibelle(donnees.getLibelle());
        type.setDescription(donnees.getDescription());
        type.setCategorie(donnees.getCategorie());
        type.setUniteMesure(donnees.getUniteMesure());
        type.setCodeIntrant(donnees.getCodeIntrant());
        return ResponseEntity.ok(typeIntrantRepository.save(type));
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> supprimerTypeIntrant(@PathVariable Long id) {
        typeIntrantRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
