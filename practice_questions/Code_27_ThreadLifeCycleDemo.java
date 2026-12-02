/* Write a Java program to demonstrate different states of a thread. Create a thread, display 
its state before start(), after start(), and after it completes execution. Use Thread.sleep() 
in the run() method to make the thread's state observable. Explain the states observed. */

// Thread Life Cycle:

// New --> Runnable --> Running --> Terminated

// States in Runnable --> Blocked, waiting, timed_waiting
// Blocked --> It is in a state of waiting to acquire the monitor lock
// Waiting --> It is in a state of waiting indefinitely until execution of another thread.
// Timed_Waiting --> It is in a state of waiting for some amount of time duration.

public class Code_27_ThreadLifeCycleDemo {
    // acts as monitor lock in sychronized block for threads
    static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread blockerThread = new Thread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(1000); // gain the lock and wait for 1s
                } catch (InterruptedException e) {
                    // Turn on the flag back on --> Tells the code that the thread is interrupted
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Main Thread (Target for Thread Life Cycle)
        Thread t = new Thread(() -> {
            try {
                synchronized (lock) {

                    lock.wait(); // grabs the lock and enters waiting state
                }
                // enters timed waiting state
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Interuppted.\n");
            }
        });

        System.out.println("State-1 (Before Start) : " + t.getState());

        blockerThread.start(); // going to grab the lock
        Thread.sleep(100); // makes main thread wait

        t.start(); // main threads starts

        System.out.println("State-2 (After Start) : " + t.getState());

        // main threads blocked so the blocker Threads grabs the lock successfully
        Thread.sleep(200);
        System.out.println("State-3 (Blocked by Blocker Thread) : " + t.getState());

        // blocker thread makes main thread wait until it's execution is completed
        blockerThread.join();
        Thread.sleep(200); // gives time for main threads to go grab the lock and wait
        System.out.println("State-4 (Waiting State) : " + t.getState());

        synchronized (lock) {
            lock.notify(); // wakes the waiting main thread
        }

        Thread.sleep(200); // gives the main thread some time to enter timed waiting
        System.out.println("State-5 (Timed Waiting State) : " + t.getState());

        t.join(); // waits until the execution is completed
        System.out.println("State-5 (After Completion) : " + t.getState());
    }
}
