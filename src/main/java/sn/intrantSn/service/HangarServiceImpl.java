package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.entity.Utilisateur;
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

}
