package com.example.project.service;

.example.project.service;

import com.example.project.model.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), any())).thenReturn(helper);
    }

    @Test
    void testSendHtmlEmail_NoBcc() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_WithBcc() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setBcc(bcc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_NullTo() {
        String[] to = null;
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        assertThrows(MessagingException.class, () -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent));
    }

    @Test
    void testSendHtmlEmail_NullCc() {
        String[] to = {"to@example.com"};
        String[] cc = null;
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setBcc(bcc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_NullBcc() {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = null;
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_EmptyTo() {
        String[] to = {};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setCc(cc);
        verify(helper).setBcc(bcc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_EmptyCc() {
        String[] to = {"to@example.com"};
        String[] cc = {};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setBcc(bcc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }

    @Test
    void testSendHtmlEmail_EmptyBcc() {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
        verify(mailSender).send(message);
    }
}