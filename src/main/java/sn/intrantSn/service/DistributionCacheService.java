package sn.intrantSn.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import sn.intrantSn.entity.dto.DemandeDistribution;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DistributionCacheService {
    private final Map<String, DemandeDistribution> cache = new ConcurrentHashMap<>();
    public String  creerDemande(DemandeDistribution demande){
        String reference  = UUID.randomUUID().toString();
        cache.put(reference,demande);
        return reference;
    }
    public DemandeDistribution recupererDemande(String reference){
        return cache.get(reference);
    }
    public void supprimerDemande(String reference){
         cache.remove(reference);
    }
    @Scheduled(fixedRate = 60000)
    public void nettoyerDemandesExpirees() {
        cache.entrySet().removeIf(entry -> entry.getValue().expiration().isBefore(LocalDateTime.now()));
    }
}
