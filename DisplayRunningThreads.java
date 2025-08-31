import java.io.*;
import java.util.*;

class XThread extends Thread {
    public void run() {
        System.out.println("Overridden Run Method");
    }
}

public class DisplayRunningThreads{
    public static void main(String[] args) {
        XThread t1 = new XThread();
        XThread t2 = new XThread();
        t1.start();
        t2.start();
        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
        int threadCount = threadGroup.activeCount();
        Thread threadList[] = new Thread[threadCount];
        threadGroup.enumerate(threadList);
        System.out.println("Active threads are:");
        for (int i = 0; i < threadCount; i++)
            System.out.println(threadList[i].getName());
    }
}

