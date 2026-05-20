import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

// генерирует заказы и кладет их в очередь
public class OrderGenerator implements Runnable {
    private static final BaseType[] BASES = BaseType.values();
    private final String clientName;
    private final OrderQueue queue;
    private final int ordersToGenerate;
    private final AtomicInteger idCounter; // общий счетчик для уникальных id
    private int generated = 0;

    public OrderGenerator(String clientName, OrderQueue queue, int ordersToGenerate, AtomicInteger idCounter) {
        this.clientName = clientName;
        this.queue = queue;
        this.ordersToGenerate = ordersToGenerate;
        this.idCounter = idCounter;
    }

    @Override
    public void run() {
        System.out.println("[" + clientName + "] Начал генерацию заказов...");
        try {
            for (int i = 1; i <= ordersToGenerate; i++) {
                Order order = createRandomOrder();
                queue.put(order); // блокируется если очередь полна
                generated++;
                Thread.sleep(ThreadLocalRandom.current().nextLong(300, 800));
            }
            System.out.println("[" + clientName + "] Сгенерировано заказов: " + generated);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + clientName + "] Прерван при генерации.");
        }
    }

    // собирает случайный заказ с пиццами и напитком
    private Order createRandomOrder() {
        int uniqueId = idCounter.getAndIncrement();
        Order order = new Order(uniqueId);
        int pizzaCount = ThreadLocalRandom.current().nextInt(1, 3);
        for (int p = 0; p < pizzaCount; p++) {
            BaseType base = BASES[ThreadLocalRandom.current().nextInt(BASES.length)];
            Pizza pizza = new PizzaBuilder()
                    .setName(clientName + "-Пицца-" + p)
                    .setBase(base)
                    .addIngredient(new Ingredient("Сыр", 50, 200))
                    .addIngredient(new Ingredient("Пепперони", 70, 300))
                    .build();
            order.addItem(pizza);
        }
        order.addItem(new Drink("Кола", 90, 150));
        if (pizzaCount >= 2) order.setDiscountStrategy(new SecondPizzaDiscount());
        return order;
    }

    public int getGeneratedCount() { return generated; }
}