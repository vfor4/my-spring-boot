package io.github.vfor4.myspringboot.application.exit;

import org.springframework.boot.ExitCodeExceptionMapper;

public class MyExitCodeExceptionMapper implements ExitCodeExceptionMapper {

    @Override
    public int getExitCode(final Throwable exception) {
        if (exception instanceof MyCustomException) {
            return 10;
        }
        return 1;
    }
}