package DSE_Task6;


import java.util.LinkedList;
import java.util.Queue;

public class CipherServiceServantPool {

    private final Queue<CipherServiceServant> pool;
    private final int poolSize = 10; 

    public CipherServiceServantPool() {
        pool = new LinkedList<>();

        for (int i = 0; i < poolSize; i++) {
            pool.add(new CipherServiceServant());
        }
    }

    public synchronized CipherServiceServant borrowServant() {
        while (pool.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        }
        return pool.poll();
    }

    public synchronized void returnServant(CipherServiceServant servant) {
        pool.offer(servant);
        notifyAll();
    }
}
