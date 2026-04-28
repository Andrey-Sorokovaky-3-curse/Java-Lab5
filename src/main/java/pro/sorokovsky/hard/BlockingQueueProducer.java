package pro.sorokovsky.hard;

import java.util.Random;

public class BlockingQueueProducer implements Runnable {
    private final BlockingQueue<Integer> queue;
    private final int producerId;
    private final int itemsToProduce;
    private final Random random = new Random();

    public BlockingQueueProducer(BlockingQueue<Integer> queue, int producerId, int itemsToProduce) {
        this.queue = queue;
        this.producerId = producerId;
        this.itemsToProduce = itemsToProduce;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Producer-" + producerId);

        try {
            for (int i = 1; i <= itemsToProduce; i++) {
                int value = random.nextInt(100) + 1;
                queue.put(value);
            }
            System.out.printf("[Producer-%d] Завершив роботу. Вироблено: %d елементів.%n",
                    producerId, itemsToProduce);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.printf("[Producer-%d] Перерваний!%n", producerId);
        }
    }
}
