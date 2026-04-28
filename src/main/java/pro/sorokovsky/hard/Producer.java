package pro.sorokovsky.hard;

import java.util.Random;

public class Producer implements Runnable {
    private final Buffer<Integer> buffer;
    private final int producerId;
    private final int itemsToProduce;
    private final Random random = new Random();

    public Producer(Buffer<Integer> buffer, int producerId, int itemsToProduce) {
        this.buffer = buffer;
        this.producerId = producerId;
        this.itemsToProduce = itemsToProduce;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Producer-" + producerId);
        try {
            for (int i = 1; i <= itemsToProduce; i++) {
                int value = random.nextInt(100) + 1;
                buffer.put(value);
                Thread.sleep(random.nextInt(100));
            }
            System.out.printf("[Producer-%d] Завершив роботу. Вироблено %d елементів.%n",
                    producerId, itemsToProduce);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.printf("[Producer-%d] Перерваний!%n", producerId);
        }
    }
}
