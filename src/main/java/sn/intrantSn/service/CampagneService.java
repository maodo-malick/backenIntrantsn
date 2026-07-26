package sn.intrantSn.service;

import sn.intrantSn.entity.Campagne;

import java.time.LocalDate;

public interface CampagneService {
    Campagne creerCampagne(String libelle, LocalDate dateDebut);
}
