package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class SynchronizedExchangerStatic {

    protected static Object object = null;

    public static synchronized void setObject(Object ob) {
        object = ob;
    }

    public static synchronized Object getObject() {
        return object;
    }

    public void setObj(Object ob) {
        synchronized (SynchronizedExchangerStatic.class) {
            object = ob;
        }
    }

    public Object getObj() {
        synchronized (SynchronizedExchangerStatic.class) {
            return object;
        }
    }
}
