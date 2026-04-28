package pro.sorokovsky.normal;

public class ChildThreadGroup extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 60; i += 3) {
            for (int j = 0; j < 3 && (i + j) <= 60; j++) {
                System.out.printf("%d-%d%n", Thread.currentThread().threadId(), i + j);
            }
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
