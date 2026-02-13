class EmailTask extends Thread {
    public void run() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        System.out.println("Email notification sent");
    }
}

public class Task10 {
    public static void main(String[] args) {
        System.out.println("Order processing started");
        new EmailTask().start();
        System.out.println("Order confirmed");
    }
}
