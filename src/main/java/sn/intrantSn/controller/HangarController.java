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
import org.springframework.web.server.ResponseStatusException;
import sn.intrantSn.entity.Distribution;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.*;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.enums.RoleEnum;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.*;
import sn.intrantSn.service.HangarService;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hangars")
@RequiredArgsConstructor
public class HangarController {
    private final HangarService hangarService;
    private final StockRepository stockRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final HangarRepository hangarRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final DistributionRepository distributionRepository;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
   public ResponseEntity<HangarResponseDto>creerHangar(@RequestBody @Valid Hangar hangar){
        Hangar hangarCree = hangarService.creerHangar(hangar);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(hangarCree));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<Page<HangarResponseDto>> listerHangars(
            @RequestParam(required = false) String region,
            Pageable pageable,
            Authentication authentication) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UtilisateurNotFoundException("Utilisateur introuvable"));

        String regionEffective = utilisateur.getRole() == RoleEnum.DRDR
                ? utilisateur.getRegion()
                : region;

        Page<Hangar> hangars = (regionEffective != null && !regionEffective.isBlank())
                ? hangarRepository.findByRegion(regionEffective, pageable)
                : hangarRepository.findAll(pageable);

        return ResponseEntity.ok(hangars.map(this::toDto));
    }
    @GetMapping("region/{region}")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<Page<HangarResponseDto>> listerHangars(@PathVariable String region, Pageable pageable){
        return ResponseEntity.ok(hangarService.listerParRegion(region,pageable).map(this::toDto));
    }
    @GetMapping("{id}")
    public ResponseEntity<HangarResponseDto> getHangarById(@PathVariable Long id){
        return ResponseEntity.ok(toDto(hangarService.getHangarById(id)));
    }
    @PatchMapping("{id}/desactiver")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<HangarResponseDto> desactiverHangar(@PathVariable Long id){
        return ResponseEntity.ok(toDto(hangarService.desactiverHangar(id)));
    }
    @PutMapping("/{hangarId}/gestionnaire/{utilisateurId}")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<HangarResponseDto> assignerGestionnaire(@PathVariable Long hangarId, @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(toDto(hangarService.assignerGestionnaire(hangarId, utilisateurId)));
    }
    @PutMapping("/{id}/distributeur/{utilisateurId}")
    @PreAuthorize("hasAnyRole('ADMIN','DRDR')")
    public ResponseEntity<HangarResponseDto> assignerDistributeur(@PathVariable Long id, @PathVariable Long utilisateurId) {

        return ResponseEntity.ok(toDto(hangarService.assignerDistributeur(id,utilisateurId)));
    }
    @GetMapping("mon-hangar")
    @PreAuthorize("hasAnyRole('GESTIONNAIRE','DISTRIBUTEUR')")
    public ResponseEntity<DashboardDto> monHangar(Authentication authentication) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Hangar hangar = utilisateur.getRole() == RoleEnum.GESTIONNAIRE
                ? hangarRepository.findByGestionnaireId(utilisateur.getId())
                .orElseThrow(() -> new RuntimeException("Aucun hangar assigné."))
                : hangarRepository.findByDistributeurId(utilisateur.getId())
                .orElseThrow(() -> new RuntimeException("Aucun hangar assigné."));

        Long nbAgriculteurs = agriculteurRepository.countByHangarId(hangar.getId());

        List<Distribution> distributions = distributionRepository.findByAgriculteurHangarId(hangar.getId());
        Map<String, Double> parCategorie = distributions.stream()
                .collect(Collectors.groupingBy(
                        d -> d.getTypeIntrant().getCategorie().name(),
                        Collectors.summingDouble(Distribution::getQuantiteDistribuee)));

        List<ActiviteDto> activites = distributions.stream()
                .sorted(Comparator.comparing(Distribution::getDateDistribution).reversed())
                .limit(5)
                .map(d -> new ActiviteDto(
                        "DISTRIBUTION",
                        "Distribution à " + d.getAgriculteur().getNom(),
                        d.getDateDistribution()))
                .toList();

        List<StockItemDto> ruptures = stockRepository.findByHangarId(hangar.getId()).stream()
                .filter(s -> s.getQuantiteDisponible() < s.getSeuilAlerte())
                .map(s -> new StockItemDto(s.getTypeIntrant().getLibelle(), s.getQuantiteDisponible(), s.getSeuilAlerte()))
                .toList();

        return ResponseEntity.ok(new DashboardDto(nbAgriculteurs, parCategorie, activites, ruptures));
    }
    private HangarResponseDto toDto(Hangar hangar) {
        HangarResponseDto dto = new HangarResponseDto();
        dto.setId(hangar.getId());
        dto.setCodeHangar(hangar.getCodeHangar());
        dto.setNomHangar(hangar.getNomHangar());
        dto.setRegion(hangar.getRegion());
        dto.setCapaciteStockage(hangar.getCapaciteStockage());
        dto.setCommune(hangar.getCommune());
        dto.setDepartement(hangar.getDepartement());
        dto.setAdresse(hangar.getAdresse());
        dto.setActif(hangar.isActif());

        if (hangar.getGestionnaire() != null) {
            UtilisateurResponseDto gestionnaireDto = new UtilisateurResponseDto();
            gestionnaireDto.setId(hangar.getGestionnaire().getId());
            gestionnaireDto.setNom(hangar.getGestionnaire().getNom());
            gestionnaireDto.setPrenom(hangar.getGestionnaire().getPrenom());
            gestionnaireDto.setEmail(hangar.getGestionnaire().getEmail());
            gestionnaireDto.setTelephone(hangar.getGestionnaire().getTelephone());
            gestionnaireDto.setRole(hangar.getGestionnaire().getRole());
            gestionnaireDto.setStatut(hangar.getGestionnaire().getStatut());
            gestionnaireDto.setMatricule(hangar.getGestionnaire().getMatricule());
            gestionnaireDto.setRegion(hangar.getGestionnaire().getRegion());
            gestionnaireDto.setDateAjout(hangar.getGestionnaire().getDateAjout());
            dto.setGestionnaire(gestionnaireDto);
        }
        if (hangar.getDistributeur()!=null){
            UtilisateurResponseDto distributeurDto = new UtilisateurResponseDto();
            distributeurDto.setId(hangar.getDistributeur().getId());
            distributeurDto.setNom(hangar.getDistributeur().getNom());
            distributeurDto.setPrenom(hangar.getDistributeur().getPrenom());
            distributeurDto.setEmail(hangar.getDistributeur().getEmail());
            distributeurDto.setTelephone(hangar.getDistributeur().getTelephone());
            distributeurDto.setRole(hangar.getDistributeur().getRole());
            distributeurDto.setStatut(hangar.getDistributeur().getStatut());
            distributeurDto.setMatricule(hangar.getDistributeur().getMatricule());
            distributeurDto.setRegion(hangar.getDistributeur().getRegion());
            distributeurDto.setDateAjout(hangar.getDistributeur().getDateAjout());
            dto.setDistributeur(distributeurDto);
        }
        Double quantiteStockee = stockRepository.findByHangarId(hangar.getId()).stream()
                .mapToDouble(Stock::getQuantiteDisponible)
                .sum();
        dto.setQuantiteStockee(quantiteStockee);


        return dto;
    }
}
