class Order implements Runnable {
    private String orderId;

    Order(String orderId) {
        this.orderId = orderId;
    }

    public void run() {
        System.out.println(Thread.currentThread().getName() + " validating " + orderId);
        try { Thread.sleep(1000); } catch (Exception e) {}
        System.out.println(Thread.currentThread().getName() + " processing payment for " + orderId);
        try { Thread.sleep(1000); } catch (Exception e) {}
        System.out.println(Thread.currentThread().getName() + " completed " + orderId);
    }
}

public class Task2 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(new Order("Order-" + i), "Worker-" + i);
            t.start();
        }
    }
}
