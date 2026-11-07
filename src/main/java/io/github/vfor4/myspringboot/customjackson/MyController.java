package io.github.vfor4.myspringboot.customjackson;

import io.github.vfor4.myspringboot.availability.MyCacheVerifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    private static final Logger log = LoggerFactory.getLogger(MyController.class);


    @PostMapping("/myobject")
    public MyObject gettingOld(@RequestBody MyObject myObject) {
        log.info("MyObject name {}, age {}, phase {}", myObject.name(), myObject.age(), myObject.phase());
        return myObject;
    }

    @PostMapping("/mymixin")
    public ClassImNotControl gettingOld(@RequestBody ClassImNotControl body) {
        log.info("ClassImNotControl username {}, password {}", body.username(), body.password());
        return body;
    }
}
