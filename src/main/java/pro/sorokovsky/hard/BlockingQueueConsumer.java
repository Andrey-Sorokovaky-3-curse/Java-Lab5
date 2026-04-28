package pro.sorokovsky.hard;

public class BlockingQueueConsumer implements Runnable {
    private final BlockingQueue<Integer> queue;
    private final int consumerId;
    private final int itemsToConsume;

    public BlockingQueueConsumer(BlockingQueue<Integer> queue, int consumerId, int itemsToConsume) {
        this.queue = queue;
        this.consumerId = consumerId;
        this.itemsToConsume = itemsToConsume;
    }
    @Override
    public void run() {
       Thread.currentThread().setName("Consumer-" + consumerId);

        try {
            for (int i = 1; i <= itemsToConsume; i++) {
                queue.take();
            }
            System.out.printf("[Consumer-%d] Завершив роботу. Спожито: %d елементів.%n",
                    consumerId, itemsToConsume);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.printf("[Consumer-%d] Перерваний!%n", consumerId);
        }
    }
}
