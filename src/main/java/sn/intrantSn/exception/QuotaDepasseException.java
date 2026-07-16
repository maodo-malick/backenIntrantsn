package sn.intrantSn.exception;

public class QuotaDepasseException extends RuntimeException {
    public QuotaDepasseException(String message) {
        super(message);
    }
}
