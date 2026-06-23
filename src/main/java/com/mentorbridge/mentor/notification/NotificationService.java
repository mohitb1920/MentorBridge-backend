package com.mentorbridge.mentor.notification;

import com.mentorbridge.mentor.booking.Booking;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class NotificationService {

    private final Optional<JavaMailSender> mailSender;
    private final boolean mailEnabled;
    private final String fromAddress;

    public NotificationService(
            Optional<JavaMailSender> mailSender,
            @Value("${app.mail.enabled:false}") boolean mailEnabled,
            @Value("${app.mail.from:noreply@mentorbridge.com}") String fromAddress) {
        this.mailSender = mailSender;
        this.mailEnabled = mailEnabled;
        this.fromAddress = fromAddress;
    }

    public void notifyBookingCreated(Booking booking) {
        String subject = "New booking request: " + booking.getTopic();
        String body = """
                Hello %s,

                You have a new session request from %s.

                Topic: %s
                Scheduled: %s

                Log in to MentorBridge to accept or reject.
                """.formatted(
                booking.getMentor().getName(),
                booking.getStudent().getName(),
                booking.getTopic(),
                booking.getScheduledAt());

        send(booking.getMentor().getEmail(), subject, body);
    }

    public void notifyBookingAccepted(Booking booking) {
        String subject = "Your session was accepted";
        String body = """
                Hello %s,

                %s accepted your session request.

                Topic: %s
                Scheduled: %s
                """.formatted(
                booking.getStudent().getName(),
                booking.getMentor().getName(),
                booking.getTopic(),
                booking.getScheduledAt());

        send(booking.getStudent().getEmail(), subject, body);
    }

    public void notifyBookingRejected(Booking booking) {
        String subject = "Your session request was declined";
        String body = """
                Hello %s,

                %s declined your session request for "%s".

                You can browse other mentors and try again.
                """.formatted(
                booking.getStudent().getName(),
                booking.getMentor().getName(),
                booking.getTopic());

        send(booking.getStudent().getEmail(), subject, body);
    }

    private void send(String to, String subject, String body) {
        if (mailEnabled && mailSender.isPresent()) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.get().send(message);
            log.info("Email sent to {}: {}", to, subject);
        } else {
            log.info("[notification] to={} subject={} body={}", to, subject, body.replace("\n", " "));
        }
    }
}
