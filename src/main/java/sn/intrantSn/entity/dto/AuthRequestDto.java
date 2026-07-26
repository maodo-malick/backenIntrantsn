package sn.intrantSn.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequestDto {
    @NotBlank(message = "Email est obligatoire")
    private String email;
    @NotBlank(message = "Le mot de passe est requis")
    private String  motDePasse;
}
