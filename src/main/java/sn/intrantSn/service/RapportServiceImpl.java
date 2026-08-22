package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.dto.RapportGeneralDto;
import sn.intrantSn.entity.dto.RapportHangarDto;
import sn.intrantSn.entity.dto.RapportRegionDto;
import sn.intrantSn.entity.dto.StockRapportDto;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Stock;
import sn.intrantSn.enums.StatutTransfertEnum;
import sn.intrantSn.exception.HangarInexistantException;
import sn.intrantSn.repository.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RapportServiceImpl implements RapportService {

    private final HangarRepository hangarRepository;
    private final StockRepository stockRepository;
    private final DistributionRepository distributionRepository;
    private final TransfertStockRepository transfertStockRepository;
    private final UtilisateurRepository utilisateurRepository;

    @Override
    public RapportHangarDto genererRapportHangar(Long hangarId) {

        Hangar hangar = hangarRepository.findById(hangarId)
                .orElseThrow(() -> new HangarInexistantException("Hangar introuvable (ID: " + hangarId + ")"));
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        var authorities = SecurityContextHolder.getContext().getAuthentication().getAuthorities();

        boolean estAdmin = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean estGestionnaireDuHangar = hangar.getGestionnaire() != null && hangar.getGestionnaire().getEmail().equals(email);
        boolean estDrdrDeLaRegion = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_DRDR"))
                && utilisateurRepository.findByEmail(email)
                .map(u -> u.getRegion().equals(hangar.getRegion()))
                .orElse(false);

        if (!estAdmin && !estGestionnaireDuHangar && !estDrdrDeLaRegion) {
            throw new AccessDeniedException("Vous n'êtes pas autorisé à consulter le rapport de ce hangar.");
        }

      return construireRapportHangar(hangar);
    }
    private RapportHangarDto construireRapportHangar(Hangar hangar){
        Long hangarId = hangar.getId();
        List<Stock> stocks = stockRepository.findByHangarId(hangar.getId());

        List<StockRapportDto> stocksDto = stocks.stream()
                .map(s -> new StockRapportDto(
                        s.getTypeIntrant().getLibelle(),
                        s.getQuantiteDisponible(),
                        s.getSeuilAlerte(),
                        s.getQuantiteDisponible() <= s.getSeuilAlerte()
                ))
                .toList();

        Long nombreDistributions = distributionRepository.countByHangarId(hangarId);
        Double quantiteTotaleDistribuee = distributionRepository.sumQuantiteDistribueeByHangarId(hangarId);
        Long nombreBeneficiaires = distributionRepository.countBeneficiairesDistinctsByHangarId(hangarId);

        Long transfertsRecus = transfertStockRepository
                .countByHangarDestinationIdAndStatutTransfertEnum(hangarId, StatutTransfertEnum.VALIDE);
        Long transfertsEnvoyes = transfertStockRepository
                .countByHangarSourceIdAndStatutTransfertEnum(hangarId, StatutTransfertEnum.VALIDE);

        return new RapportHangarDto(
                hangar.getId(),
                hangar.getNomHangar(),
                hangar.getGestionnaire() != null ? hangar.getGestionnaire().getNom()+ " " + hangar.getGestionnaire().getPrenom() : "Non assigné",
                hangar.getCapaciteStockage(),
                hangar.isActif(),
                stocksDto,
                nombreDistributions,
                quantiteTotaleDistribuee,
                transfertsRecus,
                transfertsEnvoyes,
                nombreBeneficiaires
        );
    }
    @Override
    public RapportRegionDto genererRapportRegion(String region) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        var authorities = SecurityContextHolder.getContext().getAuthentication().getAuthorities();
        boolean estAdmin = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!estAdmin) {
            boolean estDrdrDeLaRegion = utilisateurRepository.findByEmail(email)
                    .map(u -> u.getRegion().equals(region))
                    .orElse(false);
            if (!estDrdrDeLaRegion) {
                throw new AccessDeniedException("Vous n'êtes pas autorisé à consulter cette région.");
            }
        }

        return  construireRapportRegion(region);
    }
    public RapportRegionDto construireRapportRegion(String region){
        List<Hangar> hangarsRegion = hangarRepository.findByRegion(region);

        List<RapportHangarDto> rapportsHangars = hangarsRegion.stream()
                .map(this::construireRapportHangar)
                .toList();

        Long nombreTotalDistributions = rapportsHangars.stream()
                .mapToLong(RapportHangarDto::nombreDistributions)
                .sum();

        Double quantiteTotaleDistribuee = rapportsHangars.stream()
                .mapToDouble(RapportHangarDto::quantiteTotaleDistribuee)
                .sum();

        Long nombreBeneficiaires = distributionRepository.countBeneficiairesDistinctsByRegion(region);

        return new RapportRegionDto(region, rapportsHangars, nombreTotalDistributions, quantiteTotaleDistribuee, nombreBeneficiaires);
    }

    @Override
    public RapportGeneralDto genererRapportGeneral() {
        List<String> regions = hangarRepository.findToutesLesRegions();
        List<RapportRegionDto> rapportRegion = regions.stream()
                .map(this::construireRapportRegion)
                .toList();
        Long nombreTotalDistributions = rapportRegion.stream()
                .mapToLong(RapportRegionDto::nombreTotalDistributions)
                .sum();
        Long nombreBeneficiaires = distributionRepository.countBeneficiairesDistinctsGlobal();
        Double quantiteTotaleDistribuee = rapportRegion.stream()
                .mapToDouble(RapportRegionDto::quantiteTotaleDistribuee)
                .sum();
        return new RapportGeneralDto(rapportRegion,nombreTotalDistributions,quantiteTotaleDistribuee,nombreBeneficiaires);
    }
}