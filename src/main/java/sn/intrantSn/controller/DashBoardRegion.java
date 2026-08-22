package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.DashboardAdminDto;
import sn.intrantSn.entity.dto.HangarCritiqueDto;
import sn.intrantSn.entity.dto.PointEvolutionDto;
import sn.intrantSn.exception.UtilisateurNotFoundException;
import sn.intrantSn.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/dashboard/")
@RequiredArgsConstructor
public class DashBoardRegion {
    private final UtilisateurRepository utilisateurRepository;
    private final HangarRepository hangarRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final DistributionRepository distributionRepository;
    private final StockRepository stockRepository;
    @GetMapping("region")
    @PreAuthorize("hasRole('DRDR')")
    public ResponseEntity<DashboardAdminDto> dashboardRegion(Authentication authentication) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UtilisateurNotFoundException("Utilisateur introuvable"));

        List<Hangar> hangars = hangarRepository.findByRegion(utilisateur.getRegion());
        List<Long> hangarIds = hangars.stream().map(Hangar::getId).toList();

        Long totalHangars = (long) hangars.size();
        Long totalAgriculteurs = agriculteurRepository.countByHangarIdIn(hangarIds);
        Long distributions30j = distributionRepository.countByAgriculteurHangarIdInAndDateDistributionAfter(
                hangarIds, LocalDateTime.now().minusDays(30));

        List<PointEvolutionDto> evolution = IntStream.range(0, 30)
                .mapToObj(i -> LocalDate.now().minusDays(29 - i))
                .map(jour -> {
                    Long count = distributionRepository.countByAgriculteurHangarIdInAndDateDistributionBetween(
                            hangarIds, jour.atStartOfDay(), jour.plusDays(1).atStartOfDay());
                    return new PointEvolutionDto(jour.format(DateTimeFormatter.ofPattern("dd/MM")), count);
                })
                .toList();

        List<HangarCritiqueDto> critiques = hangars.stream()
                .map(h -> {
                    Double stock = stockRepository.findByHangarId(h.getId()).stream()
                            .mapToDouble(Stock::getQuantiteDisponible).sum();
                    double pct = h.getCapaciteStockage() > 0 ? (stock / h.getCapaciteStockage()) * 100 : 0;
                    return new HangarCritiqueDto(h.getNomHangar(), h.getRegion(), pct);
                })
                .filter(h -> h.getPourcentage() >= 80)
                .toList();

        return ResponseEntity.ok(new DashboardAdminDto(
                totalHangars, totalAgriculteurs, 0L, distributions30j, 0L, critiques, evolution, Map.of(), List.of()));
    }
}
