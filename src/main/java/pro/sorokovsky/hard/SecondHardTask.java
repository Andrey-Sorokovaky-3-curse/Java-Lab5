package pro.sorokovsky.hard;

import pro.sorokovsky.console.commands.Command;
import pro.sorokovsky.console.commands.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecondHardTask extends Command {
    @Override
    protected String getName() {
        return "Реалізація обмеженої черги завдань. Реалізуйте клас BlockingQueue, що підтримує обмежену чергу\n" +
                "з фіксованою максимальною кількістю елементів (задається як параметр конструктора).\n" +
                "Використовуйте механізми синхронізації для безпечного додавання та вилучення елементів з черги.\n" +
                "При спробі записати в чергу більше значень, чим допустимо – процес призупиняється до звільнення\n" +
                "місця в черзі. При спробі читання з порожньої черги – процес призупиняється до появи в ній\n" +
                "елементів. Створіть кілька потоків-виробників та споживачів, які взаємодіють з чергою";
    }

    @Override
    public void execute(Context context) {
        System.out.println("=".repeat(60));
        System.out.println("ОБМЕЖЕНА ЧЕРГА ЗАВДАНЬ (BLOCKING QUEUE)");
        System.out.println("=".repeat(60));

        int queueMaxSize = 5;
        int numProducers = 3;
        int numConsumers = 2;
        int itemsPerProducer = 10;
        int itemsPerConsumer = 15;

        System.out.printf("Параметри:%n");
        System.out.printf("  - Максимальний розмір черги: %d%n", queueMaxSize);
        System.out.printf("  - Кількість виробників: %d (по %d елементів)%n", numProducers, itemsPerProducer);
        System.out.printf("  - Кількість споживачів: %d (по %d елементів)%n", numConsumers, itemsPerConsumer);
        System.out.printf("  - Загальна кількість елементів: %d%n", numProducers * itemsPerProducer);
        System.out.println("=".repeat(60));

        System.out.print("Натисніть Enter для запуску...");
        new Scanner(System.in).nextLine();

        BlockingQueue<Integer> queue = new BlockingQueue<>(queueMaxSize);

        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= numProducers; i++) {
            BlockingQueueProducer producer = new BlockingQueueProducer(queue, i, itemsPerProducer);
            Thread thread = new Thread(producer);
            threads.add(thread);
            thread.start();
        }

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        for (int i = 1; i <= numConsumers; i++) {
            BlockingQueueConsumer consumer = new BlockingQueueConsumer(queue, i, itemsPerConsumer);
            Thread thread = new Thread(consumer);
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.err.println("Головний потік перервано!");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ВСІ ПОТОКИ ЗАВЕРШИЛИ РОБОТУ!");
        System.out.println("=".repeat(60));
    }
}
