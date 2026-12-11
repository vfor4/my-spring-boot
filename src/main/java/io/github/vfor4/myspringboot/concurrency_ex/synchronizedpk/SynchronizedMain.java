package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class SynchronizedMain {

    public static void main(String[] args) {

        var se = new SynchronizedExchanger();


        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    se.setObject(""+i);
                }
            }
        };
        Runnable r2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    System.out.println(se.getObject());
                }
            }
        };

        var t1 = new Thread(r1);
        t1.start();

        var t2 = new Thread(r2);
        t2.start();
    }
}
