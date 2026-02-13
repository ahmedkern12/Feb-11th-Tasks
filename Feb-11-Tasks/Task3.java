class Report extends Thread {
    private String reportName;

    Report(String reportName) {
        this.reportName = reportName;
    }

    public void run() {
        System.out.println(reportName + " generation started");
        try { Thread.sleep(2000); } catch (Exception e) {}
        System.out.println(reportName + " generation completed");
    }
}

public class Task3 {
    public static void main(String[] args) throws Exception {
        Report sales = new Report("Sales Report");
        Report inventory = new Report("Inventory Report");
        Report profit = new Report("Profit Report");

        sales.start();
        inventory.start();
        profit.start();

        sales.join();
        inventory.join();
        profit.join();

        System.out.println("All reports completed");
    }
}
