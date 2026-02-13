class Account {
    private int balance = 5000;

    synchronized void withdraw(String name, int amount) {
        if (balance >= amount) {
            System.out.println(name + " withdrawing " + amount);
            try { Thread.sleep(1000); } catch (Exception e) {}
            balance -= amount;
            System.out.println(name + " completed withdrawal. Remaining balance: " + balance);
        } else {
            System.out.println(name + " insufficient balance");
        }
    }
}

class Customer extends Thread {
    private Account account;
    private int amount;

    Customer(Account account, String name, int amount) {
        super(name);
        this.account = account;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(getName(), amount);
    }
}

public class Task4 {
    public static void main(String[] args) {
        Account acc = new Account();

        Customer c1 = new Customer(acc, "Customer-1", 2000);
        Customer c2 = new Customer(acc, "Customer-2", 2000);
        Customer c3 = new Customer(acc, "Customer-3", 2000);

        c1.start();
        c2.start();
        c3.start();
    }
}
