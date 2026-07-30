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
import sn.intrantSn.service.TypeIntrantService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/type-intrants")
@RequiredArgsConstructor
public class TypeIntrantController {
    private final TypeIntrantService typeIntrantService;
    @PostMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TypeIntrant>ajouterTypeIntrant(@RequestBody @Valid TypeIntrant typeIntrant){
        TypeIntrant typeIntrantCree = typeIntrantService.creerTypeIntrant(typeIntrant);
        return ResponseEntity.status(HttpStatus.CREATED).body(typeIntrantCree);
    }
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<TypeIntrant>>listeTypeIntrant(Pageable pageable){
        return ResponseEntity.ok( typeIntrantService.listerTypeIntrants(pageable));
    }

}
