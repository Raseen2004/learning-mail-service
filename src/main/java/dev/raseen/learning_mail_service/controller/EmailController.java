package dev.raseen.learning_mail_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.raseen.learning_mail_service.dto.MailRequest;
import dev.raseen.learning_mail_service.service.EmailService;
import dev.raseen.learning_mail_service.service.MimeEmailService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/mail")
public class EmailController {
    @Autowired
    private EmailService emailService;

    @Autowired
    private MimeEmailService mimeEmailService;

    @PostMapping("/simple-mail")
    public String sendMail(@Valid @RequestBody MailRequest request) {
        boolean flag = emailService.sendMail(
                request.getTo(),
                request.getSubject(),
                request.getBody());

        return flag ? "Successfully Sent" : "Error";
    }

    @PostMapping("/mime-mail")
    public String sendMimeMail(@Valid @RequestBody MailRequest request) {
        String convertIntoHtml = "<h3>Hello <b>" + request.getTo() + "</b></h3><br><p>" +
                request.getBody() +
                "</p>";
        boolean flag = mimeEmailService.sendMail(
                request.getTo(),
                request.getSubject(),
                convertIntoHtml);
        return flag ? "Successfully Sent" : "Error";
    }
}
