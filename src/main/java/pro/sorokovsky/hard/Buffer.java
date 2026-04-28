package pro.sorokovsky.hard;

import java.util.Arrays;

public class Buffer<T> {
    private final T[] buffer;
    private int count = 0;
    private int in = 0;
    private int out = 0;
    private final int capacity;

    @SuppressWarnings("unchecked")
    public Buffer(int capacity) {
        this.capacity = capacity;
        this.buffer = (T[]) new Object[capacity];
    }

    public synchronized void put(T value) throws InterruptedException {
        final String threadName = Thread.currentThread().getName();

        while (count == capacity) {
            System.out.printf("[%s] Буфер заповнений. Чекаємо...%n", threadName);
            wait();
        }

        buffer[in] = value;
        System.out.printf("[%s] Виробник додав: %s, позиція: %d%n", threadName, value, in);
        in = (in + 1) % capacity;
        count++;

        printBufferState();
        notifyAll();
    }

    public synchronized T get() throws InterruptedException {
        final String threadName = Thread.currentThread().getName();

        while (count == 0) {
            System.out.printf("[%s] Буфер порожній. Чекаємо...%n", threadName);
            wait();
        }

        T value = buffer[out];
        while (value == null) {
            System.out.printf("[%s] Буфер порожній. Чекаємо...%n", threadName);
            wait();
            value = buffer[out];
        }
        System.out.printf("[%s] Споживач отримав: %s, позиція: %d%n", threadName, value, out);

        // Очищаємо позицію (важливо для коректного виведення)
        buffer[out] = null;
        out = (out + 1) % capacity;
        count--;

        printBufferState();
        notifyAll();

        return value;
    }

    private void printBufferState() {
        System.out.print("Стан буфера: [");
        for (int i = 0; i < capacity; i++) {
            if (buffer[i] != null) {
                System.out.print(buffer[i]);
            } else {
                System.out.print("_");
            }
            if (i < capacity - 1) {
                System.out.print(", ");
            }
        }
        System.out.printf("] (заповнено: %d/%d)%n", count, capacity);
    }
}