package dev.raseen.learning_mail_service.exception;

public class MailSendingException extends RuntimeException{
    public MailSendingException(String message) {
        super(message);
    }
}
