package sn.intrantSn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.entity.dto.CampagneProgressDto;
import sn.intrantSn.entity.dto.DashboardAdminDto;
import sn.intrantSn.entity.dto.HangarCritiqueDto;
import sn.intrantSn.entity.dto.PointEvolutionDto;
import sn.intrantSn.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardAdminController {
    private final HangarRepository hangarRepository;
    private final AgriculteurRepository agriculteurRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final StockRepository stockRepository;
    private final DistributionRepository distributionRepository;
    private final CampagneRepository campagneRepository;
    private final QuotaAllocationRepository quotaAllocationRepository;
    @GetMapping("admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DashboardAdminDto> dashboardAdmin(
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String departement,
            @RequestParam(required = false) String commune) {

        List<Hangar> hangars = hangarRepository.findAll().stream()
                .filter(h -> region == null || h.getRegion().equals(region))
                .filter(h -> departement == null || h.getDepartement().equals(departement))
                .filter(h -> commune == null || h.getCommune().equals(commune))
                .toList();

        List<Long> hangarIds = hangars.stream().map(Hangar::getId).toList();

        Long totalHangars = (long) hangars.size();
        Long totalAgriculteurs = agriculteurRepository.countByHangarIdIn(hangarIds);
        Long totalUtilisateurs = utilisateurRepository.count();
        Long distributions30j = distributionRepository.countByAgriculteurHangarIdInAndDateDistributionAfter(
                hangarIds, LocalDateTime.now().minusDays(30));
        Long campagnesActives = campagneRepository.countByQuotasGeneresTrue();

        List<HangarCritiqueDto> critiques = hangars.stream()
                .map(h -> {
                    Double stock = stockRepository.findByHangarId(h.getId()).stream()
                            .mapToDouble(Stock::getQuantiteDisponible).sum();
                    double pct = h.getCapaciteStockage() > 0 ? (stock / h.getCapaciteStockage()) * 100 : 0;
                    return new HangarCritiqueDto(h.getNomHangar(), h.getRegion(), pct);
                })
                .filter(h -> h.getPourcentage() >= 80)
                .toList();
// dans dashboardAdmin()
        List<PointEvolutionDto> evolution = IntStream.range(0, 30)
                .mapToObj(i -> LocalDate.now().minusDays(29 - i))
                .map(jour -> {
                    Long count = distributionRepository.countByAgriculteurHangarIdInAndDateDistributionBetween(
                            hangarIds, jour.atStartOfDay(), jour.plusDays(1).atStartOfDay());
                    return new PointEvolutionDto(jour.format(DateTimeFormatter.ofPattern("dd/MM")), count);
                })
                .toList();

        Map<String, Long> repartition = agriculteurRepository.findAll().stream()
                .filter(a -> a.getHangar() != null && hangarIds.contains(a.getHangar().getId()))
                .collect(Collectors.groupingBy(Agriculteur::getRegion, Collectors.counting()));

        List<CampagneProgressDto> campagnes = campagneRepository.findByQuotasGeneresTrue().stream()
                .map(c -> {
                    Long generes = quotaAllocationRepository.countByCampagne(c);
                    Long consommes = quotaAllocationRepository.countByCampagneAndActifFalse(c);
                    return new CampagneProgressDto(c.getLibelle(), generes, consommes);
                })
                .toList();

        return ResponseEntity.ok(new DashboardAdminDto(
                totalHangars, totalAgriculteurs, totalUtilisateurs, distributions30j, campagnesActives,
                critiques, evolution, repartition, campagnes));
    }
}

