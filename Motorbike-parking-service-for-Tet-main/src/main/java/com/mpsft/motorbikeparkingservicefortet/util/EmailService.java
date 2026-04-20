package com.mpsft.motorbikeparkingservicefortet.util;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;


@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private TemplateEngine templateEngine;

    public void sendOtp(String email, String otp) {

        try {
            // Tạo context cho Thymeleaf
            Context context = new Context();
            context.setVariable("otp", otp);

            // Render HTML từ file otp.html
            String content = templateEngine.process("email/otpMail", context);

            // Gửi mail dạng HTML
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(email);
            helper.setSubject("Mã xác thực OTP");
            helper.setFrom("herrytrinh2005@gmail.com", "Motorbike Parking System");
            helper.setText(content, true);
            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
