/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;
import java.util.Properties;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author Mugabo
 */
public class EmailUtil {
    private static final String SENDER_EMAIL =
            System.getenv("WTC_GMAIL");

    private static final String APP_PASSWORD =
            System.getenv("WTC_GMAIL_APP_PASSWORD");

    public static void sendOTP(String recipientEmail, String otp)
            throws Exception {

        if (SENDER_EMAIL == null || APP_PASSWORD == null) {
            throw new Exception(
                    "Gmail configuration is missing."
            );
        }

        Properties properties = new Properties();

        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        Session session = Session.getInstance(
                properties,
                new javax.mail.Authenticator() {
                    @Override
                    protected PasswordAuthentication
                            getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                SENDER_EMAIL,
                                APP_PASSWORD.replaceAll("\\s", "")
                        );
                    }
                }
        );

        Message message = new MimeMessage(session);

        message.setFrom(new InternetAddress(SENDER_EMAIL));

        message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(recipientEmail)
        );

        message.setSubject("Water Tank Cleaning - Email Verification");

        message.setText(
                "Hello,\n\n"
                + "Your OTP verification code is: " + otp + "\n\n"
                + "This code expires in 5 minutes.\n"
                + "Do not share this code with anyone.\n\n"
                + "Water Tank Cleaning Management System"
        );

        Transport.send(message);
    }
    
}
