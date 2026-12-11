package io.github.vfor4.myspringboot.concurrency_ex.threadlocal;

public class InheritanceLocalThreadMain {

    public static void main(String[] args) {
        var tlocal = new ThreadLocal<String>();
        var inThreadLocal = new InheritableThreadLocal<String>();

        var t1 = new Thread(() -> {
            tlocal.set("thread1");
            inThreadLocal.set("inherit thread1");
            var tChild = new Thread(()->{
                var value1 = tlocal.get();
                System.out.println(value1);

                var inValue1 = inThreadLocal.get();
                System.out.println(inValue1);
            });
            tChild.start();
        });
        t1.start();
    }
}
