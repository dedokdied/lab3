import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

// класс-оркестратор, управляет всей системой пиццерии
public class PizzeriaSystem {
    private final OrderQueue queue;
    private final List<OrderGenerator> generators;
    private final List<OrderProcessor> processors;
    private final List<Thread> generatorThreads;
    private final List<Thread> processorThreads;
    private final AtomicInteger idCounter;

    // конструктор принимает настройки системы
    public PizzeriaSystem(int clients, int chefs, int ordersPerClient, int queueCapacity) {
        this.queue = new OrderQueue(queueCapacity);
        this.idCounter = new AtomicInteger(1);
        this.generators = new ArrayList<>();
        this.processors = new ArrayList<>();
        this.generatorThreads = new ArrayList<>();
        this.processorThreads = new ArrayList<>();

        // создаем клиентов (генераторов)
        for (int i = 1; i <= clients; i++) {
            OrderGenerator gen = new OrderGenerator("Клиент-" + i, queue, ordersPerClient, idCounter);
            generators.add(gen);
            generatorThreads.add(new Thread(gen, "Генератор-" + i));
        }

        // создаем поваров (процессоров)
        for (int i = 1; i <= chefs; i++) {
            OrderProcessor proc = new OrderProcessor("Повар-" + i, queue);
            processors.add(proc);
            processorThreads.add(new Thread(proc, "Обработчик-" + i));
        }
    }

    // запускает систему: стартует все потоки
    public void start() {
        System.out.println("\n[Система] Запуск генераторов...");
        for (Thread t : generatorThreads) t.start();

        System.out.println("[Система] Запуск обработчиков...");
        for (Thread t : processorThreads) t.start();
    }

    // ждет завершения работы всех потоков и выводит итоги
    public void waitForCompletion() {
        try {
            // ждем пока все клиенты закончат генерацию
            for (Thread t : generatorThreads) t.join();

            System.out.println("[Система] Все заказы сгенерированы. Закрываю очередь...");
            queue.close(); // сигнал поварам, что новых заказов не будет

            // ждем пока повара обработают всё, что осталось в очереди
            for (Thread t : processorThreads) t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[Система] Главный поток прерван.");
        }

        printStats();
    }

    // выводит статистику работы, используя простые циклы
    private void printStats() {
        int totalGenerated = 0;
        for (OrderGenerator gen : generators) {
            totalGenerated += gen.getGeneratedCount();
        }

        int totalProcessed = 0;
        for (OrderProcessor proc : processors) {
            totalProcessed += proc.getProcessedCount();
        }

        System.out.println("\n=== ИТОГИ РАБОТЫ ===");
        System.out.println("Сгенерировано заказов: " + totalGenerated);
        System.out.println("Обработано заказов:    " + totalProcessed);
        System.out.println("Остаток в очереди:     " + queue.size());
        System.out.println("Система завершила работу корректно.");
    }
}