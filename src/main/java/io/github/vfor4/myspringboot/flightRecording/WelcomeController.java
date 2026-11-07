package io.github.vfor4.myspringboot.flightRecording;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/hello")
    public String sayHello() throws InterruptedException {
        var jfrEvent = new MyJavaFlightRecorderEvent();
        jfrEvent.id = 1;
        jfrEvent.message = "Additional message";
        jfrEvent.begin();
        Thread.sleep(2000);
        jfrEvent.commit();
        return "Hello there!";
    }
}
