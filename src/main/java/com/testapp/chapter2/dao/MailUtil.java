package com.testapp.chapter2.dao;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class MailUtil {
    public static void sendMail(String to, String from, String subject, String body,
                                boolean bodyIsHTML) throws MessagingException {
        String mailUser = System.getenv("MAIL_USER");
        String mailPass = System.getenv("MAIL_PASSWORD");
        if (mailUser == null || mailUser.isBlank() || mailPass == null || mailPass.isBlank()) {
            throw new MessagingException("Missing MAIL_USER or MAIL_PASSWORD environment variable.");
        }

        //1 - get a mail session
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtps");
        props.put("mail.smtps.host", "smtp.gmail.com");
        props.put("mail.smtps.port", 465);
        props.put("mail.smtps.auth", "true");
        props.put("mail.smtps.quitwait", "false");
        Session session = Session.getInstance(props);
        session.setDebug(true);

        //2 - create message
        Message message = new MimeMessage(session);
        message.setSubject(subject);

        if(bodyIsHTML) {
            message.setContent(body, "text/html; charset=UTF-8");
        } else {
            message.setText(body);
        }

        // 3 - address the message
        String sender = (from != null && !from.isBlank()) ? from : mailUser;
        Address fromAddress = new InternetAddress(sender);
        Address toAddress = new InternetAddress(to);
        message.setFrom(fromAddress);
        message.setRecipient(Message.RecipientType.TO, toAddress);

        //4 - send the message
        Transport transport = session.getTransport();
        try {
            transport.connect(mailUser, mailPass);
            transport.sendMessage(message, message.getAllRecipients());
        } finally {
            transport.close();
        }
    }
}
