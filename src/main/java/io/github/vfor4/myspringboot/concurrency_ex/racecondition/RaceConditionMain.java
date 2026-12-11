package io.github.vfor4.myspringboot.concurrency_ex.racecondition;

public class RaceConditionMain {

    public static void main(String[] args) {

        var counter = new Counter();


        var t1 = new Thread(getReading(counter));
        t1.start();

        var t2 = new Thread(getWriting(counter));
        t2.start();
    }

    public static Runnable getReading(Counter counter) {
        return () -> {
            for (int i = 0; i < 5; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + ": " + counter.getCount());
            }
        };
    }

    public static Runnable getWriting(Counter counter) {
        return () -> {
            for (int i = 0; i < 1_0000_000; i++) {
                counter.incAndGet();
            }
            System.out.println(Thread.currentThread().getName() + ": " + counter.getCount());
        };
    }
}
