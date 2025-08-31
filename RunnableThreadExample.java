public class RunnableThreadExample implements Runnable {

    private String threadName;

    public RunnableThreadExample(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        System.out.println("Thread " + threadName + " started");

        // Your thread logic here
        // For example, you could perform a task, access a resource, or wait for an event.

        System.out.println("Thread " + threadName + " finished");
    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(new RunnableThreadExample("Thread 1"));
        Thread thread2 = new Thread(new RunnableThreadExample("Thread 2"));

        thread1.start();
        thread2.start();
    }
}
