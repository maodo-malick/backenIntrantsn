package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Agriculteur;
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
    public List<Agriculteur> listerParRegion(String region) {
        List<Agriculteur>agriculteurList = new ArrayList<>();
        agriculteurList = agriculteurRepository.findAgriculteursByRegion(region);
        return agriculteurList;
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
}
