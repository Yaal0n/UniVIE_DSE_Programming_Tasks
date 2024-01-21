package main;

public class PollObject<T> {
    private T result;
    private boolean isComplete = false;

    public synchronized void setResult(T result) {
        this.result = result;
        this.isComplete = true;
        notifyAll(); // Notify any waiting threads
    }

    public synchronized T getResult() {
        return result;
    }

    public synchronized boolean isComplete() {
        return isComplete;
    }

    public synchronized void waitForResult() {
        while (!isComplete) {
        	System.out.println("Waiting for pollObject result");
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
