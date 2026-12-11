package io.github.vfor4.myspringboot.concurrency_ex;

public class SharedObject {

    public static void main(String[] args) {

        MyObject mo = new MyObject();

        var r1 = new MyRunnable(mo);
//        var r2 = new MyRunnable(mo);

        var t1 = new Thread(r1);
        t1.start();
        var t2 = new Thread(r1);
        t2.start();
    }
}
