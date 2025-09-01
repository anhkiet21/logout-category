package service;


import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailService {
    public static void sendOtp(String toEmail, String otp) {
        final String from = "kietccc21@gmail.com";  // Email gửi
        final String password = "wnikpjumgbriovko"; // App password 

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );
            message.setSubject("Your OTP Code");
            message.setText("Your OTP is: " + otp + "\nThis OTP is valid for 5 minutes.");

            Transport.send(message);
            System.out.println("✅ OTP email sent to " + toEmail);

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }
}
