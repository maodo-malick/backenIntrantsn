package sn.intrantSn.entity.dto;

import java.time.LocalDateTime;

public record DemandeDistribution(Long agriculteurId, Long typeIntrantId, Long hangarId,
                                  Double quantite, String code, LocalDateTime expiration, Long utilisateurId) {
}
