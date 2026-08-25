package sn.intrantSn.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioSmsService {

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.auth-token}")
    private String authToken;

    @Value("${twilio.from-number}")
    private String fromNumber;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    public void envoyerSms(String numeroDestinataire, String message) {
        try {
            Message.creator(
                    new PhoneNumber("+221" + numeroDestinataire),
                    new PhoneNumber(fromNumber),
                    message
            ).create();
        } catch (Exception e) {
            System.err.println("Erreur envoi SMS Twilio : " + e.getMessage());
            System.out.println("[FALLBACK SMS] Pour " + numeroDestinataire + " : " + message);
        }
    }
}