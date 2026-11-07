package io.github.vfor4.myspringboot.availability;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.availability.AvailabilityChangeEvent;
import org.springframework.boot.availability.LivenessState;
import org.springframework.boot.availability.ReadinessState;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class MyCacheVerifier {

	private static final Logger log = LoggerFactory.getLogger(MyCacheVerifier.class);
	private final ApplicationEventPublisher eventPublisher;

	public MyCacheVerifier(ApplicationEventPublisher eventPublisher) {
		this.eventPublisher = eventPublisher;
	}

	public void checkMyCache() {
		try {
			throw new MyCacheBrokenException("Shut down MyCache, not enough memory to start up");
		}
		catch (MyCacheBrokenException ex) {
			log.error("MyCache is down; {}", ex.getMessage());
			AvailabilityChangeEvent.publish(this.eventPublisher, ex, ReadinessState.REFUSING_TRAFFIC);
		}
	}

}