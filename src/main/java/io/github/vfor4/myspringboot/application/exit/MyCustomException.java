package io.github.vfor4.myspringboot.application.exit;

public class MyCustomException extends RuntimeException {
    public MyCustomException(String message) {
        super(message);
    }
}
