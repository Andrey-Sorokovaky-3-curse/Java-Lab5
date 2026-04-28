package pro.sorokovsky.simple;

public class ChildThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 60; i++) {
            System.out.printf("%d-%d%n", Thread.currentThread().threadId(), i);
        }
    }
}
