package pro.sorokovsky.hard;

import java.util.Random;

public class Consumer implements Runnable {
    private final Buffer<Integer> buffer;
    private final int consumerId;
    private final int itemsToConsume;
    private final Random random = new Random();

    public Consumer(Buffer<Integer> buffer, int consumerId, int itemsToConsume) {
        this.buffer = buffer;
        this.consumerId = consumerId;
        this.itemsToConsume = itemsToConsume;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Consumer-" + consumerId);

        try {
            for (int i = 1; i <= itemsToConsume; i++) {
                buffer.get();
            }
            System.out.printf("[Consumer-%d] Завершив роботу. Спожито %d елементів.%n",
                    consumerId, itemsToConsume);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.printf("[Consumer-%d] Перерваний!%n", consumerId);
        }
    }
}
