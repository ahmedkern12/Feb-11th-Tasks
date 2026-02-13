import java.time.LocalTime;

class LoginTask extends Thread {
    private String name;

    LoginTask(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println(name + " login start time: " + LocalTime.now());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        System.out.println(name + " login success");
    }
}

public class Task1 {
    public static void main(String[] args) throws Exception {
        LoginTask[] threads = new LoginTask[10];

        for (int i = 0; i < 10; i++) {
            threads[i] = new LoginTask("Thread-" + (i + 1));
            System.out.println(threads[i].getName() + " state before start: " + threads[i].getState());
            threads[i].start();
        }

        for (int i = 0; i < 10; i++) {
            threads[i].join();
            System.out.println(threads[i].getName() + " state after execution: " + threads[i].getState());
        }
    }
}
