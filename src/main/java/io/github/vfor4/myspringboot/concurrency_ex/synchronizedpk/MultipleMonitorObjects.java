package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class MultipleMonitorObjects {

    private final Object object1 = new Object();
    private final Object object2 = new Object();

    private int count1 = 0;
    private int count2 = 0;

    public void incCount1() {
        synchronized (this.object1) {
            this.count1++;
        }
    }

    public void incCount2() {
        synchronized (this.object2) {
            this.count2++;
        }
    }

}
