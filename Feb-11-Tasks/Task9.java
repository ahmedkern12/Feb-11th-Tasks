class Account {
    String name;
    int balance = 1000;

    Account(String name) {
        this.name = name;
    }
}

class TransferDeadlock extends Thread {
    Account from;
    Account to;
    int amount;

    TransferDeadlock(Account from, Account to, int amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    public void run() {
        synchronized (from) {
            try { Thread.sleep(500); } catch (Exception e) {}
            synchronized (to) {
                from.balance -= amount;
                to.balance += amount;
                System.out.println("Transferred " + amount + " from " + from.name + " to " + to.name);
            }
        }
    }
}

class TransferSafe extends Thread {
    Account a;
    Account b;
    int amount;

    TransferSafe(Account a, Account b, int amount) {
        this.a = a;
        this.b = b;
        this.amount = amount;
    }

    public void run() {
        Account first = a.name.compareTo(b.name) < 0 ? a : b;
        Account second = a.name.compareTo(b.name) < 0 ? b : a;

        synchronized (first) {
            synchronized (second) {
                a.balance -= amount;
                b.balance += amount;
                System.out.println("Safe transfer " + amount + " from " + a.name + " to " + b.name);
            }
        }
    }
}

public class Task9 {
    public static void main(String[] args) throws Exception {
        Account a = new Account("A");
        Account b = new Account("B");

        new TransferDeadlock(a, b, 100).start();
        new TransferDeadlock(b, a, 200).start();

        Thread.sleep(2000);
        System.out.println("Fixing deadlock");

        new TransferSafe(a, b, 100).start();
        new TransferSafe(b, a, 200).start();
    }
}
