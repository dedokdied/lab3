import java.util.LinkedList;
import java.util.Queue;

// очередь заказов
public class OrderQueue { // класс очереди заказов
    private final Queue<Order> queue = new LinkedList<>();
    private final int capacity;
    private boolean closed = false;

    public OrderQueue(int capacity) { this.capacity = capacity; }

    // кладем заказ, ждем если очередь полна
    public synchronized void put(Order order) throws InterruptedException {
        while (queue.size() >= capacity && !closed) wait();
        if (closed) return;
        queue.add(order);
        System.out.println("[Очередь] Заказ #" + order.getId() + " добавлен | в очереди: " + queue.size());
        notifyAll();
    }

    // забираем заказ, ждем если очередь пуста
    public synchronized Order take() throws InterruptedException {
        boolean firstWait = true;
        while (queue.isEmpty() && !closed) {
            if (firstWait) {
                System.out.println("[Очередь] Пуста — обработчик ждёт...");
                firstWait = false;
            }
            wait();
        }
        if (queue.isEmpty() && closed) return null;
        Order order = queue.poll();
        System.out.println("[Очередь] Заказ #" + order.getId() + " взят на обработку | осталось: " + queue.size());
        notifyAll(); // будим тех, кто ждет положить заказ
        return order;
    }

    // сигнал что новых заказов не будет
    public synchronized void close() { closed = true; notifyAll(); }
    public synchronized int size() { return queue.size(); }
}