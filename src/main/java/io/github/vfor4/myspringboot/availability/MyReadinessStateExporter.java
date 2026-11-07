package io.github.vfor4.myspringboot.availability;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.availability.AvailabilityChangeEvent;
import org.springframework.boot.availability.ReadinessState;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class MyReadinessStateExporter {

	final Logger log = LoggerFactory.getLogger(MyReadinessStateExporter.class);

	@EventListener
	public void onStateChange(final AvailabilityChangeEvent<ReadinessState> event) {
		final var path = Path.of("/tmp/healthy");
		switch (event.getState()) {
			case ACCEPTING_TRAFFIC -> {
                try {
					Files.deleteIfExists(path);
                    Files.createFile(path);
					log.info("Accepting traffic; create file {}", path);
                } catch (IOException e) {
					log.error("Failed to create /tmp/healthy", e);
                }
            }
			case REFUSING_TRAFFIC -> {
				try {
					Files.deleteIfExists(path);
					log.info("Refusing traffic; delete file {}", path);
				} catch (IOException e) {
					log.error("Failed to delete /tmp/healthy", e);
				}
			}
		}
	}

}