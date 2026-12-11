package io.github.vfor4.myspringboot.concurrency_ex.threadlocal;

public class ThreadLocalObjectExample {

    public static void main(String[] args) {
        var threadLocal = ThreadLocal.withInitial(Object::new);

        var t1 = new Thread(() -> {
            var var1 = threadLocal.get();
            System.out.println(Thread.currentThread().getName() + ": " +var1);
        });
        t1.start();

        var t2 = new Thread(() -> {
            var var1 = threadLocal.get();
            System.out.println(Thread.currentThread().getName() + ": " +var1);
        });
        t2.start();

        var threadLocal2 = new ThreadLocal<>() {
            @Override
            protected Object initialValue() {
                return new Object();
            }
        };

    }
}
