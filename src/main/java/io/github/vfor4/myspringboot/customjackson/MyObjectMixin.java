package io.github.vfor4.myspringboot.customjackson;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.boot.jackson.JacksonMixin;

@JacksonMixin(ClassImNotControl.class)
class MyObjectMixin {
    @JsonIgnore
    String password;
}