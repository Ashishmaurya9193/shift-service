package com.gigshift.allocation.shift.catalog.event;

import com.gigshift.allocation.shift.catalog.model.Shift;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class ShiftEventPublisher {

    private final NotificationEventProducer notificationEventProducer;

    public ShiftEventPublisher(NotificationEventProducer notificationEventProducer) {
        this.notificationEventProducer = notificationEventProducer;
    }

    public void publishShiftCreated(Shift shift) {
        log.info("notify shift created: {}", shift);
        sendShiftEmail(shift, "New shift available");
    }

    public void publishShiftUpdated(Shift shift) {
        log.info("notify shift updated: {}", shift);
        sendShiftEmail(shift, "Shift updated");
    }

    private void sendShiftEmail(Shift shift, String subject) {
        String text = """
                A shift is available – claim it now!

                Title      : %s
                Address    : %s
                Skill      : %s
                Start time : %s

                Description: %s
                """.formatted(
                shift.getTitle(),
                shift.getAddress(),
                shift.getRequiredSkills(),
                shift.getStartTime(),
                shift.getDescription()
        );

        notificationEventProducer.sendEmail(
                "Aashicasper@gmail.com",
                subject,
                text,
                String.valueOf(new Date().toInstant().getEpochSecond())
        );
    }
}


   /* public void publishShiftCreated(Shift shift){
        log.info("notify shift created: {}", shift);
        // should send to workers who match the job description
        // TODO need to format email
        notificationEventProducer.sendEmail("aashicasper@gmail.com", shift.getTitle(), shift.getDescription(), String.valueOf(new Date().toInstant().getEpochSecond()));
    }

    public void publishShiftUpdated(Shift shift){
        // should re-send to workers who match the job description?
        notificationEventProducer.sendEmail("aashicasper@gmail.com", shift.getTitle(), shift.getDescription(), String.valueOf(new Date().toInstant().getEpochSecond()));
    } */


