package sn.intrantSn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import sn.intrantSn.config.JwtUtil;
import sn.intrantSn.entity.dto.AuthRequestDto;
import sn.intrantSn.entity.dto.AuthResponseDto;
import sn.intrantSn.entity.Utilisateur;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetail;
    private final JwtUtil jwtUtil;
    @PostMapping("login")
 public ResponseEntity<AuthResponseDto>login(@RequestBody @Valid AuthRequestDto request){
        Utilisateur utilisateur = (Utilisateur) userDetail.loadUserByUsername(request.getEmail());
        String jwt = jwtUtil.generateToken(utilisateur);
        AuthResponseDto response = new AuthResponseDto();
        response.setToken(jwt);
        response.setId(utilisateur.getId());
        response.setEmail(utilisateur.getEmail());
        response.setRole(utilisateur.getRole());
        response.setRegion(utilisateur.getRegion());
        return ResponseEntity.status(HttpStatus.OK).body(response);
}
}
