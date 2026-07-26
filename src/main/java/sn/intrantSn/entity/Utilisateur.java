package sn.intrantSn.entity;

import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import sn.intrantSn.enums.RoleEnum;
import sn.intrantSn.enums.StatutEnum;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "utilisateurs")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Utilisateur implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(nullable = false)
    private String telephone;
    @Column(unique = true)
    private String email;
    @Column(nullable = false)
    private String motDePasse;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleEnum role;
    @Enumerated(EnumType.STRING)
    private StatutEnum statut;
    @Column(nullable = false,unique = true)
    private String matricule;
    private LocalDateTime dateAjout;
    private String region;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_"+this.role));
    }

    @Override
    public @Nullable String getPassword() {
        return this.motDePasse;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
    public boolean  isEnabled(){
        if (statut==StatutEnum.ACTIF){
            return true;        }
        return false;
    }
    public boolean isAccountNonExpired(){
        return  true;
    }
    public boolean isAccountNonLocked(){
        return true;
    }
}
