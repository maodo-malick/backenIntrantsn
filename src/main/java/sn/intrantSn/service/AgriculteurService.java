package sn.intrantSn.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.QuotaAllocation;

import java.util.List;

public interface AgriculteurService {
    Agriculteur enrollerAgriculteur(Agriculteur agriculteur);
    Page<Agriculteur> listerParRegion(String region, Pageable pageable);
    Agriculteur modifierAgriculteur(Long id, Agriculteur agriculteur);
    List<Agriculteur> rechercher(String motCle, String region);
    Agriculteur rechercherParCni(String numeroNational, String region);
}
