package io.github.vfor4.myspringboot.externalConfig;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyConfigController {

    private final MyConfig myConfig;
    private final MyRandomConfig myRandomConfig;

    public MyConfigController(final MyConfig myConfig, final MyRandomConfig myRandomConfig) {
        this.myConfig = myConfig;
        this.myRandomConfig = myRandomConfig;
    }

    @GetMapping("/my-config")
    public MyConfig sayHello() {
        return myConfig;
    }

    @GetMapping("/my-random-config")
    public MyRandomConfig myRandomConfig() {
        return myRandomConfig;
    }
}
