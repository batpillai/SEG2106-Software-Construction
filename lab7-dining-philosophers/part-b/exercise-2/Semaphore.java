// A simple implementation of a counting semaphore
public class Semaphore {
    private int value;

    public Semaphore(int initialValue) {
        value = initialValue;
    }

    public synchronized void acquire() {
        while (value == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("InterruptedException: " + e.getMessage());
            }
        }
        value--;
    }

    public synchronized void release() {
        value++;
        notify();
    }
}