package pro.sorokovsky.hard;

import pro.sorokovsky.console.commands.Command;
import pro.sorokovsky.console.commands.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FirstHardCommand extends Command {
    @Override
    protected String getName() {
        return "Реалізація задачі виробника-споживача. Створіть клас Buffer, який використовуватиме масив для\n" +
                "зберігання елементів. Реалізуйте методи put та get, які будуть синхронізовані для додавання та\n" +
                "вилучення елементів з буфера відповідно. Реалізуйте два класи Producer та Consumer, які реалізують\n" +
                "інтерфейс Runnable. Producer має додавати елементи до буфера, а Consumer - вилучати їх. У методі\n" +
                "main створіть кілька потоків виробників та споживачів, що працюватимуть одночасно і\n" +
                "додаватимуть/видалятимуть числа в буфер, та забезпечте правильну синхронізацію для уникнення\n" +
                "станів гонок. Після кожної операції читання/запису необхідно виводити яка операція виконана та стан\n" +
                "буфера.";
    }

    @Override
    public void execute(Context context) {
        System.out.println("=".repeat(60));
        System.out.println("ЗАДАЧА ВИРОБНИК-СПОЖИВАЧ");
        System.out.println("=".repeat(60));
        int bufferSize = 5;
        int numProducers = 3;
        int numConsumers = 2;
        int itemsPerProducer = 10;
        int itemsPerConsumer = 15;

        System.out.print("Параметри:\n");
        System.out.printf("  - Розмір буфера: %d\n", bufferSize);
        System.out.printf("  - Кількість виробників: %d (по %d елементів)\n",
                numProducers, itemsPerProducer);
        System.out.printf("  - Кількість споживачів: %d (по %d елементів)\n",
                numConsumers, itemsPerConsumer);
        System.out.printf("  - Загальна кількість елементів: %d\n",
                numProducers * itemsPerProducer);
        System.out.println("=".repeat(60));

        System.out.print("Натисніть Enter для запуску...");
        new Scanner(System.in).nextLine();

        final var buffer = new Buffer<Integer>(bufferSize);

                List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= numProducers; i++) {
            Producer producer = new Producer(buffer, i, itemsPerProducer);
            Thread thread = new Thread(producer);
            threads.add(thread);
            thread.start();
        }

        for (int i = 1; i <= numConsumers; i++) {
            Consumer consumer = new Consumer(buffer, i, itemsPerConsumer);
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
