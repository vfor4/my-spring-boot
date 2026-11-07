package io.github.vfor4.myspringboot.externalConfig;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.UUID;

@ConfigurationProperties("my-random")
public class MyRandomConfig {

    private Integer randInteger;
    private Long randLong;
    private UUID randUUID;

    public MyRandomConfig(Integer randInteger, Long randLong, UUID randUUID) {
        this.randInteger = randInteger;
        this.randLong = randLong;
        this.randUUID = randUUID;
    }


    public Integer getRandInteger() {
        return randInteger;
    }

    public Long getRandLong() {
        return randLong;
    }

    public UUID getRandUUID() {
        return randUUID;
    }
}
