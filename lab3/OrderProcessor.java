// поток-повар, забирает заказы из очереди и имитирует готовку
public class OrderProcessor implements Runnable {
    private static final long PREPARE_TIME_MS = 400;
    private static final long COOK_TIME_MS = 600;
    private static final long DELIVER_TIME_MS = 500;
    private final String chefName;
    private final OrderQueue queue;
    private int processed = 0;

    public OrderProcessor(String chefName, OrderQueue queue) {
        this.chefName = chefName;
        this.queue = queue;
    }

    @Override
    public void run() {
        System.out.println("[" + chefName + "] Кухня готова к работе.");
        try {
            while (true) {
                Order order = queue.take(); // блокируется пока нет заказов
                if (order == null) break; // очередь закрыта и пуста
                processOrder(order);
                processed++;
            }
            System.out.println("[" + chefName + "] Обработано заказов: " + processed);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + chefName + "] Прерван при обработке.");
        }
    }

    // имитация этапов приготовления и смена статусов
    private void processOrder(Order order) {
        System.out.println("[" + chefName + "] Начал готовить заказ #" + order.getId());
        try {
            Thread.sleep(PREPARE_TIME_MS); order.nextState();
            Thread.sleep(COOK_TIME_MS); order.nextState();
            Thread.sleep(DELIVER_TIME_MS); order.nextState();
            order.printReceipt();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + chefName + "] Прерван. Заказ #" + order.getId() + " помечен как отменённый.");
            order.nextState(); order.nextState();
            order.printReceipt();
        }
    }

    public int getProcessedCount() { return processed; }
}