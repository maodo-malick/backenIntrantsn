package sn.intrantSn.service;

import sn.intrantSn.entity.Hangar;

import java.util.List;
import java.util.Optional;

public interface HangarService {
    Hangar creerHangar(Hangar hangar);
    List<Hangar> listerHangars();
    Hangar getHangarById(Long id);
    Hangar desactiverHangar(Long id);
    Hangar assignerGestionnaire(Long hangarId, Long utilisateurId);
}
