
class EvenNumbers implements Runnable {

    public void run() {
        System.out.println("Even Numbers:");

        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}

class OddNumbers implements Runnable {

    public void run() {
        System.out.println("Odd Numbers:");

        for (int i = 1; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}

public class RunnableExample {
    public static void main(String[] args) {

        EvenNumbers even = new EvenNumbers();
        OddNumbers odd = new OddNumbers();

        Thread t1 = new Thread(even);
        Thread t2 = new Thread(odd);

        t1.start();
        t2.start();
    }
}

