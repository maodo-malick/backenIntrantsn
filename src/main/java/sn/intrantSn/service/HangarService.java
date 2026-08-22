package sn.intrantSn.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.dto.HangarResponseDto;

import java.util.List;
import java.util.Optional;

public interface HangarService {
    Hangar creerHangar(Hangar hangar);
    Page<Hangar> listerParRegion(String region, Pageable pageable);
    Hangar getHangarById(Long id);
    Page<Hangar> listerHangars(Pageable pageable);
    Hangar desactiverHangar(Long id);
    Hangar assignerGestionnaire(Long hangarId, Long utilisateurId);
    Hangar assignerDistributeur( Long id,  Long utilisateurId);
}
