package io.github.vfor4.myspringboot.application.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;

public class MyAppEventsListener implements ApplicationListener<ApplicationReadyEvent> {

    final Logger log = LoggerFactory.getLogger(MyAppEventsListener.class);

    @Override
    public void onApplicationEvent(final ApplicationReadyEvent event) {
        var context = event.getApplicationContext();
        log.info("Context ID: {}", context.getId());
        log.info("Display name: {}", context.getDisplayName());
        log.info("Bean count: {}", context.getBeanDefinitionCount());
    }
}
