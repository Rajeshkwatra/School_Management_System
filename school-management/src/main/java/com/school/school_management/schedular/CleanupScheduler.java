package com.school.school_management.schedular;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.Instant;


@Component
public class CleanupScheduler {

    @Scheduled(fixedRateString = "3600000") // every hour for now
    public void hourlyTask(){
        System.out.println("Scheduler running at " + Instant.now());
    }


}
