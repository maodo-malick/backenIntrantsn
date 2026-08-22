package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.entity.dto.HangarResponseDto;
import sn.intrantSn.enums.RoleEnum;
import sn.intrantSn.exception.HangarInexistantException;
import sn.intrantSn.repository.HangarRepository;
import sn.intrantSn.repository.UtilisateurRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class HangarServiceImpl implements HangarService{
    private final HangarRepository hangarRepository;
    private final UtilisateurRepository utilisateurRepository;
    @Override
    public Hangar creerHangar(Hangar hangar) {
        Long seq = hangarRepository.prochainCodeHangar();
        String code = "HG" + String.format("%04d", seq);
         hangar.setCodeHangar(code);
        return hangarRepository.save(hangar);
    }

    @Override
    public Page<Hangar> listerParRegion(String region, Pageable pageable) {
        return hangarRepository.findByRegion(region,pageable);
    }

    @Override
    public Page<Hangar> listerHangars(Pageable pageable) {
        return hangarRepository.findAll(pageable);
    }

    @Override
    public Hangar getHangarById(Long id) {
        return hangarRepository.findById(id).orElseThrow(()->new RuntimeException("Hangar introuvable"));
    }

    @Override
    public Hangar desactiverHangar(Long id) {
        Hangar hangar= hangarRepository.findById(id).orElseThrow(()->new RuntimeException("Aucun Hangar n'a été trouver avec ce Id"));
        hangar.setActif(false);
        return hangarRepository.save(hangar);
    }

    @Override
    public Hangar assignerGestionnaire(Long hangarId, Long utilisateurId) {
        Hangar hangar = hangarRepository.findById(hangarId)
                .orElseThrow(() -> new HangarInexistantException("Hangar introuvable (ID: " + hangarId + ")"));
        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable (ID: " + utilisateurId + ")"));

        hangar.setGestionnaire(utilisateur);
        return hangarRepository.save(hangar);
    }

    @Override
    public Hangar assignerDistributeur(Long id, Long utilisateurId) {
        Hangar hangar = hangarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hangar introuvable"));

        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (utilisateur.getRole() != RoleEnum.DISTRIBUTEUR) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Seul un utilisateur avec le rôle DISTRIBUTEUR peut être assigné à un hangar."
            );
        }
        if (!hangar.isActif()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le hangar selectionné n'est pas en activité "
            );
        }

        hangar.setDistributeur(utilisateur);
      return   hangarRepository.save(hangar);

    }

}
