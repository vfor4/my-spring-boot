package io.github.vfor4.myspringboot.application.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ExitCodeExceptionMapper;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.web.server.context.WebServerInitializedEvent;
import org.springframework.context.ApplicationListener;

public class MyAppWebServiceReadyListener implements ApplicationListener<WebServerInitializedEvent> {

    final Logger log = LoggerFactory.getLogger(MyAppWebServiceReadyListener.class);

    @Override
    public void onApplicationEvent(final WebServerInitializedEvent event) {
        var webServer = event.getWebServer();
        log.info("Server: {}", webServer);
        log.info("Port: {}", webServer.getPort());
    }
}
