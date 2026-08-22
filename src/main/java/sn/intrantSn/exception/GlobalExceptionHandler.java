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
                        ex.getMessage(),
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
                        ex.getMessage(),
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
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(CodeExpireException.class)
    public ResponseEntity<ErrorResponse>handleCodeExpire(CodeExpireException ex){
        return ResponseEntity
                .status(HttpStatus.GONE)
                .body(new ErrorResponse(
                        HttpStatus.GONE.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(CodeInvalideException.class)
    public ResponseEntity<ErrorResponse>handleCodeinvalide(CodeInvalideException ex){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(HttpStatus.BAD_REQUEST.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""));
    }
    @ExceptionHandler(BaremeDejaExistantException.class)
    public ResponseEntity<ErrorResponse>handleBaremeDejeExistant(BaremeDejaExistantException ex){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(HttpStatus.CONFLICT.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(TypeIntrantInexistant.class)
    public ResponseEntity<ErrorResponse>handleTypeIntrantInexistant(TypeIntrantInexistant ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(CampagneNotFound.class)
    public ResponseEntity<ErrorResponse>handleCampagneNotFound(CampagneNotFound ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(TransfertIntrouvableException.class)
    public ResponseEntity<ErrorResponse>handleTransfertIntrouvable(TransfertIntrouvableException ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(TropDeRequetesException.class)
    public ResponseEntity<ErrorResponse>handleTropDeRequest(TropDeRequetesException ex){
        return ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body(new ErrorResponse(
                        HttpStatus.TOO_MANY_REQUESTS.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
    @ExceptionHandler(StockInsuffisantException.class)
    public ResponseEntity<ErrorResponse>handleStockInsuffisant(StockInsuffisantException ex){
        return  ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
    }
   @ExceptionHandler(UtilisateurNotFoundException.class)
   public ResponseEntity<ErrorResponse>handleUtilisateurNotFound(UtilisateurNotFoundException ex){
        return  ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
   }
   @ExceptionHandler(HangarNotAssigned.class)
   public ResponseEntity<ErrorResponse>handleHangarNotAssignedException(HangarNotAssigned ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage(),
                        LocalDateTime.now(),
                        ""
                ));
   }
    public record  ErrorResponse(int status, String message, LocalDateTime timestamp, String path){}
}
