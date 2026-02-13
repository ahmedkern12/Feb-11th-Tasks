class Inventory {
    private int stock = 100;

    void updateStock(String name, int qty) {
        System.out.println(name + " logging update request");
        synchronized (this) {
            if (stock >= qty) {
                try { Thread.sleep(1000); } catch (Exception e) {}
                stock -= qty;
                System.out.println(name + " updated stock. Remaining: " + stock);
            } else {
                System.out.println(name + " insufficient stock");
            }
        }
    }
}

class Worker extends Thread {
    private Inventory inventory;
    private int qty;

    Worker(Inventory inventory, String name, int qty) {
        super(name);
        this.inventory = inventory;
        this.qty = qty;
    }

    public void run() {
        inventory.updateStock(getName(), qty);
    }
}

public class Task5 {
    public static void main(String[] args) {
        Inventory inv = new Inventory();

        new Worker(inv, "Worker-1", 30).start();
        new Worker(inv, "Worker-2", 50).start();
        new Worker(inv, "Worker-3", 40).start();
    }
}
