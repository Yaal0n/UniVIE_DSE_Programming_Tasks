package helpers;

public class PollObject<T> {
    private T result;
    private boolean isComplete = false;

    public synchronized void setResult(T result) {
        this.result = result;
        this.isComplete = true;
        notifyAll();
    }

    public synchronized T getResult() {
        return result;
    }

    public synchronized boolean isComplete() {
        return isComplete;
    }

    public synchronized void waitForResult() {
        while (!isComplete) {
            try {
            	System.out.println("Polling result...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
