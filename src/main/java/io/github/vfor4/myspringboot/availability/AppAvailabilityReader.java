package io.github.vfor4.myspringboot.availability;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.availability.ApplicationAvailability;
import org.springframework.stereotype.Component;

@Component
public class AppAvailabilityReader {

    private static final Logger log =
            LoggerFactory.getLogger(AppAvailabilityReader.class);
    private final ApplicationAvailability applicationAvailability;

    AppAvailabilityReader(ApplicationAvailability applicationAvailability) {
        this.applicationAvailability = applicationAvailability;
    }

    @PostConstruct
    public void show() throws InterruptedException {
        log.info("readiness: {}", this.applicationAvailability.getReadinessState().name());
        log.info("liveness: {}",this.applicationAvailability.getLivenessState().name());
    }
}
