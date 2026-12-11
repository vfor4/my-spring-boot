package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class SharedMonitorObject {

    private Object monitor = null;

    private int count = 0;

    public SharedMonitorObject(Object ob) {
        if (ob == null) {
            throw new IllegalArgumentException("Monitor object is null");
        }
        this.monitor = ob;
    }


    public void incCounter() {
        synchronized (this.monitor) {
            this.count++;
        }
    }
}
