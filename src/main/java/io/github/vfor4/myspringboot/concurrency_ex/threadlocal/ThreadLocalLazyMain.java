package io.github.vfor4.myspringboot.concurrency_ex.threadlocal;

public class ThreadLocalLazyMain {

    public static void main(String[] args) {
        var tlocal = new ThreadLocal<String>();

        String value = tlocal.get();
        if(value == null) {
            tlocal.set("lazy value");
            value = tlocal.get();
        }
        System.out.println(value);

    }
}
