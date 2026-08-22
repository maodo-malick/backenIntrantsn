package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.Utilisateur;
import sn.intrantSn.enums.StatutEnum;
import sn.intrantSn.exception.UtilisateurDejaExistantException;
import sn.intrantSn.repository.UtilisateurRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UtilisateurServiceImpl implements UtilisateurService, UserDetailsService {
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return utilisateurRepository.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("Utilisateur introuvable avec l'email : "+email));
    }

    @Override
    public Utilisateur  creerUtilisateur( Utilisateur utilisateur) {
      if (utilisateurRepository.findByEmail(utilisateur.getEmail()).isPresent()){
          throw new UtilisateurDejaExistantException("Ce Email est déjà utiliser ");
      }else {
            utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
            utilisateur.setStatut(StatutEnum.ACTIF);
            utilisateur.setDateAjout(LocalDateTime.now());
          Long seq = utilisateurRepository.prochainNumeroMatricule();
          String matricule = "MAT" + String.format("%04d", seq);
          utilisateur.setMatricule(matricule);
            utilisateurRepository.save(utilisateur);
      }
      return utilisateur;
    }

    @Override
    public Page<Utilisateur> listerUtilisateur(Pageable pageable) {
        return utilisateurRepository.findAll(pageable);
    }

}
