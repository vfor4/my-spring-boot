package io.github.vfor4.myspringboot.concurrency_ex;

public class MyRunnable implements Runnable {
    private int count = 0;
    private MyObject myObject;

    public MyRunnable() {
    }

    public MyRunnable(MyObject myObject) {
        this.myObject = myObject;
    }

    @Override
    public void run() {
        System.out.println(myObject);
        for (int i = 0; i < 1_000_000; i++) {
            synchronized (this) {
                this.count++;
            }
        }
        synchronized (this) {
        System.out.println(Thread.currentThread().getName() + "; i: " + count);
        }
    }
}
