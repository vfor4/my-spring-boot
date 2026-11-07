package io.github.vfor4.myspringboot.application.mbean;

import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.jmx.export.annotation.ManagedResource;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@ManagedResource(objectName = "com.example:type=MyService,name=MyServiceMBean",
        description = "My custom MBean")
public class MyAppInfoMBeanImpl implements MyAppInfoMBean{

    @ManagedAttribute
    @Override
    public String getAppName() {
        return "My Application Name";
    }

    @ManagedAttribute
    @Override
    public long getNowEpochSecond() {
        return Instant.now().getEpochSecond();
    }
}
