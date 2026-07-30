package sn.intrantSn.service;

import org.springframework.stereotype.Component;
import sn.intrantSn.exception.TropDeRequetesException;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiterService {

    private final Map<String, LocalDateTime> dernierAppel = new ConcurrentHashMap<>();
    private static final long DELAI_MIN_SECONDES = 30;

    public void verifierLimite(String email) {
        LocalDateTime dernier = dernierAppel.get(email);
        if (dernier != null && dernier.plusSeconds(DELAI_MIN_SECONDES).isAfter(LocalDateTime.now())) {
            throw new TropDeRequetesException("Veuillez patienter avant de renvoyer une nouvelle demande.");
        }
        dernierAppel.put(email, LocalDateTime.now());
    }
}
