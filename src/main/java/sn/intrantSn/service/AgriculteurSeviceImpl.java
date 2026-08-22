package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
import sn.intrantSn.entity.QuotaAllocation;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.exception.AgriculteurDejaEnrollerException;
import sn.intrantSn.exception.AgriculteurNotFound;
import sn.intrantSn.repository.AgriculteurRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AgriculteurSeviceImpl implements AgriculteurService {
    private final AgriculteurRepository agriculteurRepository;
    @Override
    public Agriculteur enrollerAgriculteur(Agriculteur agriculteur) {
        String cni = agriculteur.getNumeroNational();
     if (agriculteur.getNumeroNational()!=null && agriculteurRepository.existsByNumeroNational(cni)){
         throw new AgriculteurDejaEnrollerException("Agriculteur déjà enroller");
     }

     agriculteur.setDateEnrolement(LocalDateTime.now());
     return agriculteurRepository.save(agriculteur);
    }




    @Override
    public Page<Agriculteur> listerParRegion(String region, Pageable pageable) {
        return agriculteurRepository.findByRegion(region, pageable);
    }

    @Override
    public Agriculteur modifierAgriculteur(Long id, Agriculteur agriculteur) {
        Agriculteur existant = agriculteurRepository.findById(id)
                .orElseThrow(() -> new AgriculteurNotFound("Aucun Agriculteur avec cet Id n'a été trouvé"));
        existant.setNom(agriculteur.getNom());
        existant.setPrenom(agriculteur.getPrenom());
        existant.setTelephone(agriculteur.getTelephone());
        existant.setRegion(agriculteur.getRegion());
        existant.setDepartement(agriculteur.getDepartement());
        existant.setCommune(agriculteur.getCommune());
        existant.setSurfaceExploite(agriculteur.getSurfaceExploite());
        existant.setCulturePrincipale(agriculteur.getCulturePrincipale());
        existant.setDateModifiee(LocalDateTime.now());
        return agriculteurRepository.save(existant);
    }
    @Override
    public List<Agriculteur> rechercher(String motCle, String region) {
        return agriculteurRepository
                .findByRegionAndNomContainingIgnoreCaseOrRegionAndTelephoneContaining(region, motCle, region, motCle);
    }

    @Override
    public Agriculteur rechercherParCni(String numeroNational, String region) {
        return agriculteurRepository
                .findByNumeroNationalAndRegion(numeroNational, region)
                .orElseThrow(() -> new AgriculteurNotFound("Aucun agriculteur trouvé pour ce CNI dans votre région."));
    }


}
