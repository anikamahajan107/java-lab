
class MyThread extends Thread {

    public void run() {

        System.out.println(getName() + " Started");

        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
        }

        System.out.println(getName() + " Completed");
    }
}

public class JoinExample {
    public static void main(String[] args)
            throws InterruptedException {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.setName("Thread1");
        t2.setName("Thread2");
        t3.setName("Thread3");

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        t3.join();

        System.out.println("All threads completed execution");
    }
}

