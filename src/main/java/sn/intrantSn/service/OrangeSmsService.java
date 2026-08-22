package sn.intrantSn.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.Map;

@Service
public class OrangeSmsService {

    @Value("${orange.sms.client-id}")
    private String clientId;

    @Value("${orange.sms.client-secret}")
    private String clientSecret;

    @Value("${orange.sms.sender-address}")
    private String senderAddress;

    private final RestTemplate restTemplate = new RestTemplate();
    private String tokenCache;
    private long tokenExpiration;

    public void envoyerSms(String numeroDestinataire, String message) {
        String token = obtenirToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = Map.of(
                "outboundSMSMessageRequest", Map.of(
                        "address", "tel:+221" + numeroDestinataire,
                        "senderAddress", senderAddress,
                        "outboundSMSTextMessage", Map.of("message", message)
                )
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        try {
            restTemplate.postForEntity(
                    "https://api.orange.com/smsmessaging/v1/outbound/" + senderAddress + "/requests",
                    request,
                    String.class
            );
        } catch (Exception e) {
            System.err.println("Erreur envoi SMS Orange : " + e.getMessage());
            // Fallback : log en console pour ne pas bloquer la démo si l'API échoue
            System.out.println("[FALLBACK SMS] Pour " + numeroDestinataire + " : " + message);
        }
    }

    private String obtenirToken() {
        if (tokenCache != null && System.currentTimeMillis() < tokenExpiration) {
            return tokenCache;
        }

        String credentials = Base64.getEncoder()
                .encodeToString((clientId + ":" + clientSecret).getBytes());

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Basic " + credentials);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "client_credentials");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(
                "https://api.orange.com/oauth/v3/token", request, Map.class
        );

        tokenCache = (String) response.getBody().get("access_token");
        int expiresIn = Integer.parseInt(response.getBody().get("expires_in").toString());
        tokenExpiration = System.currentTimeMillis() + (expiresIn * 1000L);

        return tokenCache;
    }
}