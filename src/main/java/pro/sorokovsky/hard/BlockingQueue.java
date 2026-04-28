package pro.sorokovsky.hard;

import pro.sorokovsky.common.container.Queue;

public class BlockingQueue<T> {
    private final Queue<T> queue;
    private final int maxSize;
    private final Object lock = new Object();

    public BlockingQueue(int maxSize) {
        this.queue = new Queue<>();
        this.maxSize = maxSize;
    }

    public void put(T item) throws InterruptedException {
        synchronized (lock) {
            String threadName = Thread.currentThread().getName();

            while (queue.size() == maxSize) {
                System.out.printf("[%s] Черга заповнена (%d/%d). Чекаємо...%n",
                        threadName, queue.size(), maxSize);
                lock.wait();
            }

            queue.offer(item);
            System.out.printf("[%s] Додав: %s | Стан черги: %s (розмір: %d/%d)%n",
                    threadName, item, getQueueState(), queue.size(), maxSize);

            lock.notifyAll();
        }
    }

    public T take() throws InterruptedException {
        synchronized (lock) {
            String threadName = Thread.currentThread().getName();

            while (queue.isEmpty()) {
                System.out.printf("[%s] Черга порожня (0/%d). Чекаємо...%n",
                        threadName, maxSize);
                lock.wait();
            }

            T element = queue.poll();
            System.out.printf("[%s] Отримав: %s | Стан черги: %s (розмір: %d/%d)%n",
                    threadName, element, getQueueState(), queue.size(), maxSize);

            lock.notifyAll();

            return element;
        }
    }

    public boolean isEmpty() {
        synchronized (lock) {
            return queue.isEmpty();
        }
    }

    public boolean isFull() {
        synchronized (lock) {
            return queue.size() == maxSize;
        }
    }

    public int size() {
        synchronized (lock) {
            return queue.size();
        }
    }

    private String getQueueState() {
        if (queue.isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (T item : queue) {
            sb.append(item).append(", ");
        }

        sb.setLength(sb.length() - 2);
        sb.append("]");
        return sb.toString();
    }
}
