package com.example.InfluenceurMarque.serviceImpl;

import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@Data
@NoArgsConstructor
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendRegistrationEmail(String toEmail, String link) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject("Complete Your Registration");

            String htmlContent = """
                <p>Hello,</p>
                <p>Thank you for signing up!</p>
                <p>Please <a href="%s">click here</a> to complete your registration.</p>
                <p>This link will expire in 15 minutes.</p>
                <br>
                <p>Best regards,<br>DS-InfluenceurMarque</p>
                """.formatted(link);

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
