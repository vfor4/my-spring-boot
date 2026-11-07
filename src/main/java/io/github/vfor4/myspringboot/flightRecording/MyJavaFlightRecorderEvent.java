package io.github.vfor4.myspringboot.flightRecording;

import jdk.jfr.Category;
import jdk.jfr.Description;
import jdk.jfr.Event;
import jdk.jfr.Label;
import jdk.jfr.Name;

@Name("MyJavaFlightRecorderEvent")
@Label("MyJavaFlightRecorderEvent Label")
@Description("A simple java flight recorder")
@Category({"Example", "Testing"})
public class MyJavaFlightRecorderEvent extends Event {
    @Label("Greeting Id")
    int id;

    @Label("Greeting message")
    String message;
}
