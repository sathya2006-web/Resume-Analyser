package com.ai.Resume.analyser.mail;


import brevo.ApiClient;
import brevo.ApiException;
import brevo.Configuration;
import brevoApi.TransactionalEmailsApi;
import brevoModel.SendSmtpEmail;
import brevoModel.SendSmtpEmailSender;
import brevoModel.SendSmtpEmailTo;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import java.util.Collections;
@Service
public class mailService {

    @Value("${apiKey}")
    private String apiKey;

    @Autowired
    private TemplateEngine templateEngine;

    private static final String SENDER_EMAIL = "vakasathya123@gmail.com";

    private TransactionalEmailsApi client() {
        ApiClient apiClient = Configuration.getDefaultApiClient();
        apiClient.setApiKey(apiKey);
        return new TransactionalEmailsApi(apiClient);
    }

    public void sentVerifyOtp(String username, String email, String otp) {

        Context context = new Context();
        context.setVariable("username", username);
        context.setVariable("email", email);
        context.setVariable("otp", otp);

        String html = templateEngine.process("verify-otp", context);

        SendSmtpEmail mail = new SendSmtpEmail()
                .sender(new SendSmtpEmailSender()
                        .name("Resume Analyser")
                        .email(SENDER_EMAIL))
                .to(Collections.singletonList(
                        new SendSmtpEmailTo().email(email).name(username)))
                .subject("Email verification OTP")
                .htmlContent(html);

        try {
            client().sendTransacEmail(mail);
        } catch (ApiException e) {
            System.out.println("Brevo status: " + e.getCode());
            System.out.println("Brevo response: " + e.getResponseBody());
            throw new RuntimeException("Verify OTP email failed");
        }
    }

    public void sentResetOtp(String username, String email, String otp) {

        Context context = new Context();
        context.setVariable("username", username);
        context.setVariable("email", email);
        context.setVariable("otp", otp);

        String html = templateEngine.process("reset-otp", context);

        SendSmtpEmail mail = new SendSmtpEmail()
                .sender(new SendSmtpEmailSender()
                        .name("Resume Analyser")
                        .email(SENDER_EMAIL))
                .to(Collections.singletonList(
                        new SendSmtpEmailTo().email(email).name(username)))
                .subject("Reset password OTP")
                .htmlContent(html);

        try {
            client().sendTransacEmail(mail);
        } catch (ApiException e) {
            System.out.println("Brevo status: " + e.getCode());
            System.out.println("Brevo response: " + e.getResponseBody());
            throw new RuntimeException("Reset OTP email failed");
        }
    }
}
