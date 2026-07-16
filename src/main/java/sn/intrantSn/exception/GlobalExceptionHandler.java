package sn.intrantSn.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AgriculteurNotFound.class)
    public ResponseEntity<ErrorResponse>handleAgriculteurNotFound(AgriculteurNotFound ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        "Agriculteur introuvable",
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(QuotaDejaExistantException.class)
    public ResponseEntity<ErrorResponse>handleQuotaDejaExistant(QuotaDejaExistantException ex){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(
                        HttpStatus.CONFLICT.value(),
                        "Quota existe déjà",
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(QuotaIntrouvableException.class)
    public ResponseEntity<ErrorResponse>handleQuotaIntrouvable(QuotaIntrouvableException ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        "Quota introuvable",
                        LocalDateTime.now(),
                        ""
                ));
    }
    public record  ErrorResponse(int status, String message, LocalDateTime timestamp, String path){}
}
