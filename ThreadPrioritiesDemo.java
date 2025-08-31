public class ThreadPrioritiesDemo {

    public static void main(String[] args) {
        Thread thread1 = new Thread(new MyThread("Thread 1"), "Thread-1");
        Thread thread2 = new Thread(new MyThread("Thread 2"), "Thread-2");
        Thread thread3 = new Thread(new MyThread("Thread 3"), "Thread-3");

        // Set priorities
        thread1.setPriority(Thread.MIN_PRIORITY);  // Lowest priority
        thread2.setPriority(Thread.NORM_PRIORITY); // Normal priority
        thread3.setPriority(Thread.MAX_PRIORITY);  // Highest priority

        thread1.start();
        thread2.start();
        thread3.start();
    }
}

class MyThread implements Runnable {

    private String threadName;

    public MyThread(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(1000); // Simulate some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
