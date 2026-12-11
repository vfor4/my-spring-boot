package io.github.vfor4.myspringboot.concurrency_ex.threadlocal;

public class ThreadLocalBasicExample {

    public static void main(String[] args) {
        var threadLocal = new ThreadLocal<String>();

        var t1 = new Thread(() -> {
            threadLocal.set("var thread local 0");
            try {
                Thread.sleep(1999);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            var var1 = threadLocal.get();
            System.out.println(Thread.currentThread().getName() + ": " +var1);
        });
        t1.start();

        var t2 = new Thread(() -> {
            threadLocal.set("var thread local 1");
            try {
                Thread.sleep(1999);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            var var1 = threadLocal.get();
            System.out.println(Thread.currentThread().getName() + ": " +var1);
        });
        t2.start();
    }
}
