package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class ShareMonitorObjectMain {

    public static void main(String[] args) {

        var sharedMonitor = new Object();


       var so1 = new SharedMonitorObject(sharedMonitor);
        var so2 = new SharedMonitorObject(sharedMonitor);

        var t1 = new Thread(()->{
            so1.incCounter();
        });
        t1.start();

        var t2 = new Thread(()->{
            so2.incCounter();
        });
        t2.start();
    }
}
