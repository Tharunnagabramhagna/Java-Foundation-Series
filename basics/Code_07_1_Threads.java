// Synchronization Example
class BankAcc {
    // bal --> balance ; amt --> amount
    synchronized void withdraw(double bal, double amt) {
        if (bal >= amt) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing " + amt + ".\n");
            bal -= amt;
            System.out.println("Current Balance : " + bal);
        } else
            System.out.println("Insufficient Balance.\n");
    }
}

class sharedData {
    int data;
    boolean avaliable = false;

    synchronized void produce(int value) throws InterruptedException {
        // if data is avaliable then producer waits
        while (avaliable)
            wait();

        data = value;

        System.out.println("Produced : " + data);

        avaliable = true;

        notifyAll();
    }

    synchronized void consume() throws InterruptedException {
        // if data is not avaliable consumer waits
        while (!avaliable)
            wait();

        System.out.println("Consumed : " + data);

        avaliable = false;

        notifyAll();
    }
}

public class Code_07_1_Threads {
    static Object spoon = new Object();
    static Object fork = new Object();
    public static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Synchoronization Method Example\n");

        BankAcc bc1 = new BankAcc();

        Thread b1 = new Thread(() -> {
            bc1.withdraw(1000, 700);
        });

        Thread b2 = new Thread(() -> {
            bc1.withdraw(1000, 600);
        });

        b1.setName("Person-1");
        b2.setName("Person-2");

        b1.start();
        b2.start();

        // Dead-lock Example
        System.out.println("\nDead-lock Example\n");

        Thread you = new Thread(() -> {
            synchronized (spoon) {
                System.out.println("You: Holding Spoon, Waiting for Fork...");
            }
            synchronized (fork) {
                System.out.println("You: Eating!\n");
            }
        });

        Thread friend = new Thread(() -> {
            synchronized (fork) {
                System.out.println("Friend: Holding Fork, Waiting for Spoon...");
            }
            synchronized (spoon) {
                System.out.println("Friend : Eating!\n");
            }
        });

        you.start();
        friend.start();

        // Inter-Thread Communciation
        System.out.println("\n--Inter-Thread Communciation--\n");

        sharedData d1 = new sharedData();

        Thread producer = new Thread(() -> {
            try {
                d1.produce(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                d1.consume();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();


        System.out.println("\n--isAlive() Method Example--\n");
        Thread worker = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Worker: Waiting for signal...");
                    lock.wait(); // waits until notify
                    System.out.println("Worker : Signal received! Working...");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Worker: Work finished!");
            }
        });

        worker.start();
        Thread.sleep(200);

        System.out.println("Is the worker Alive (Before notify) : " + worker.isAlive());

        synchronized (lock) {
            lock.notify();
        }

        worker.join(); // waits until the work finished

        System.out.println("Is the worker Alive (After join) : " + worker.isAlive());

        // Daemon Thread - (specially used for runnning background tasks)
        System.out.println("\n--Daemon Thread--\n");

        Thread DaemonThread = new Thread(() -> {
            while(true) { // infinite loop
                System.out.println("Daemon Thread is running background tasks..\n");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        DaemonThread.setDaemon(true); // mark it as daemon Thread
        DaemonThread.start();

        System.out.println("Main Thread task is running...\n");
        Thread.sleep(1500); // main thread works for 1.5s
        // as the main thread is terminated so the same works for the daemon thread too.
        System.out.println("Main Thread task is Completed!"); 
    }
}
