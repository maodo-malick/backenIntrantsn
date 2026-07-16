package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
        return ResponseEntity.ok(typeIntrantCree);
    }
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<TypeIntrant>>listeTypeIntrant(){
        List<TypeIntrant>typeIntrantList= new ArrayList<>();
        typeIntrantList= typeIntrantService.listerTypeIntrants();
        return ResponseEntity.ok(typeIntrantList);
    }

}
