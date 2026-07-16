package sn.intrantSn.service;

import sn.intrantSn.entity.Agriculteur;

import java.util.List;

public interface AgriculteurService {
    Agriculteur enrollerAgriculteur(Agriculteur agriculteur);
    List<Agriculteur> listerParRegion(String region);
    Agriculteur modifierAgriculteur(Long id, Agriculteur agriculteur);
}
