package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Hangar;
import sn.intrantSn.repository.HangarRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class HangarServiceImpl implements HangarService{
    private final HangarRepository hangarRepository;
    @Override
    public Hangar creerHangar(Hangar hangar) {
        return hangarRepository.save(hangar);
    }

    @Override
    public List<Hangar> listerHangars() {
        return hangarRepository.findAll();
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


}
