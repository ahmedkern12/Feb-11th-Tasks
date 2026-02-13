class TicketCounter {
    int tickets = 10;

    void bookUnsafe(String name, int n) {
        if (tickets >= n) {
            try { Thread.sleep(500); } catch (Exception e) {}
            tickets -= n;
            System.out.println(name + " booked " + n + " tickets. Remaining: " + tickets);
        } else {
            System.out.println(name + " booking failed");
        }
    }

    synchronized void bookSafe(String name, int n) {
        if (tickets >= n) {
            try { Thread.sleep(500); } catch (Exception e) {}
            tickets -= n;
            System.out.println(name + " booked " + n + " tickets. Remaining: " + tickets);
        } else {
            System.out.println(name + " booking failed");
        }
    }
}

public class Task6 {
    public static void main(String[] args) throws Exception {
        TicketCounter counter1 = new TicketCounter();
        Thread[] t1 = new Thread[5];

        for (int i = 0; i < 5; i++) {
            int id = i + 1;
            t1[i] = new Thread(() -> counter1.bookUnsafe("User-" + id, 3));
            t1[i].start();
        }

        for (Thread t : t1) t.join();

        System.out.println(" After Synchronization ");

        TicketCounter counter2 = new TicketCounter();
        Thread[] t2 = new Thread[5];

        for (int i = 0; i < 5; i++) {
            int id = i + 1;
            t2[i] = new Thread(() -> counter2.bookSafe("User-" + id, 3));
            t2[i].start();
        }

        for (Thread t : t2) t.join();
    }
}
