package sn.intrantSn.entity.dto;

import jakarta.validation.constraints.NotBlank;
import sn.intrantSn.enums.RoleEnum;
import lombok.Data;

@Data

public class AuthResponseDto {
    private String token;
    private Long id;
    private String email;
    private RoleEnum role;
    private String region;

}
