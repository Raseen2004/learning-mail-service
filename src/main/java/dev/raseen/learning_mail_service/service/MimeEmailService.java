package dev.raseen.learning_mail_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import dev.raseen.learning_mail_service.exception.MailSendingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MimeEmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private SpringTemplateEngine templateEngine;

    public boolean sendMail(String to, String subject, String body) {
        try {
            Context context = new Context();
            context.setVariable("recipient", to);
            context.setVariable("message", body);
            String html = templateEngine.process(
                    "welcome-email",
                    context);
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true);

            messageHelper.setTo(to);
            messageHelper.setSubject(subject);

            messageHelper.setText(html, true);
            mailSender.send(mimeMessage);
            return true;
        } catch (Exception e) {
            throw new MailSendingException("Failed to send email to " + to);
        }
    }
}
