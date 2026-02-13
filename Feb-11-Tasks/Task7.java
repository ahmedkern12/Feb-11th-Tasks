import java.util.Random;

class Payment extends Thread {
    private Random r = new Random();

    Payment(String name) {
        super(name);
    }

    public void run() {
        int t = 1000 + r.nextInt(2000);
        try { Thread.sleep(t); } catch (Exception e) {}
        System.out.println(getName() + " payment completed in " + t + " ms");
    }
}

public class Task7 {
    public static void main(String[] args) {
        new Payment("Payment-1").start();
        new Payment("Payment-2").start();
        new Payment("Payment-3").start();
    }
}
