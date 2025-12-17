package org.example.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.util.Properties;

public class Mail {

    public static void sendReportMail(String toEmail, String pdfPath) {
        final String fromEmail = "vigneshvenketesh24@gmail.com";
        final String appPassword = "sittbsdhhgucnzet";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, appPassword);
            }
        });

        try {
            MimeMessage message = new MimeMessage(session);
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            message.setSubject("Student Report PDF");

            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Dear Student,\n\nPlease find attached your report.\n\nRegards,\nVM School");

            MimeBodyPart attachment = new MimeBodyPart();
            attachment.attachFile(new File(pdfPath));

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachment);

            message.setContent(multipart);

            Transport.send(message);
            System.out.println("📧 Email sent successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error sending email");
            e.printStackTrace();
        }
    }
}
