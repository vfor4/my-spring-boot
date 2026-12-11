package io.github.vfor4.myspringboot.concurrency_ex.synchronizedpk;

public class SynchronizedExchanger {

    protected Object object = null;

    public synchronized void setObject(Object ob) {
        this.object = ob;
    }

    public synchronized Object getObject() {
        return this.object;
    }

    public void setObj(Object ob) {
        synchronized (this) {
            this.object = ob;
        }
    }

    public Object getObj() {
        synchronized (this) {
            return this.object;
        }
    }
}
