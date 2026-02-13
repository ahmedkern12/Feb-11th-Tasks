class LogScanner extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Scanning logs cycle " + i);
            try { Thread.sleep(5000); } catch (Exception e) {}
        }
    }
}

public class Task8 {
    public static void main(String[] args) throws Exception {
        LogScanner t = new LogScanner();
        System.out.println("State before start: " + t.getState());
        t.start();

        for (int i = 0; i < 4; i++) {
            Thread.sleep(2000);
            System.out.println("Current state: " + t.getState());
        }

        t.join();
        System.out.println("State after completion: " + t.getState());
    }
}
