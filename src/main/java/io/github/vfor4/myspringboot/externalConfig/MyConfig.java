package io.github.vfor4.myspringboot.externalConfig;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("my-service")
public class MyConfig {

    String name;
    Integer port;

    public MyConfig(String name, String pName, Integer port) {
        this.name = name;
        this.port = port;
    }
    public String getName() {
        return name;
    }

    public Integer getPort() {
        return port;
    }
}
