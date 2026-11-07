package io.github.vfor4.myspringboot.availability;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
public class MyAppAvailabilityController {

    private final MyCacheVerifier myCacheVerifier;

    @Autowired
    public MyAppAvailabilityController(MyCacheVerifier myCacheVerifier) {
        this.myCacheVerifier = myCacheVerifier;
    }

    @GetMapping("/api/readiness")
    public String getMyAppReadiness() {
        myCacheVerifier.checkMyCache();
        if (Files.exists(Path.of("/tmp/healthy"))) {
            return "up";
        }
        return "down";
    }
}
