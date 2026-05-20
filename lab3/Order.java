import java.util.ArrayList;
import java.util.List;

// заказ, хранит товары, скидку и текущий статус
public class Order implements OrderItem {
    private final int id;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderState state;
    private DiscountStrategy discountStrategy;

    public Order(int id) {
        this.id = id;
        this.state = new AcceptedState();
    }

    public int getId() { return id; }

    // добавление товара в общий список
    public synchronized void addItem(OrderItem item) { items.add(item); }

    // установка стратегии скидки
    public synchronized void setDiscountStrategy(DiscountStrategy strategy) { this.discountStrategy = strategy; }

    // переводим заказ в следующий статус
    public synchronized void nextState() { this.state = this.state.next(this); }

    // считаем базовую цену без скидки
    private double calculateBaseCost() {
        double total = 0;
        for (OrderItem item : items) total += item.getCost();
        return total;
    }

    // считаем калории
    private int calculateCalories() {
        int total = 0;
        for (OrderItem item : items) total += item.getCalories();
        return total;
    }

    // считаем количество пицц
    private int calculatePizzaCount() {
        int count = 0;
        for (OrderItem item : items) count += item.getPizzaCount();
        return count;
    }

    @Override
    public synchronized double getCost() {
        double base = calculateBaseCost();
        return discountStrategy != null ? discountStrategy.apply(base, this) : base;
    }
    @Override
    public synchronized int getCalories() { return calculateCalories(); }
    @Override
    public synchronized int getPizzaCount() { return calculatePizzaCount(); }
    @Override
    public String getName() { return "Заказ #" + id; }
    public synchronized String getStatusDescription() { return state.getDescription(); }

    // формируем текст чека
    private synchronized String formatReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nЧЕК: ").append(getName()).append(" | Статус: ").append(state.getDescription()).append("\n");
        sb.append("----------------------------\n");
        for (OrderItem item : items) {
            sb.append(String.format("• %-30s | %.2f руб. | %d ккал%n", item.getName(), item.getCost(), item.getCalories()));
        }
        sb.append("----------------------------\n");
        double base = calculateBaseCost();
        sb.append(String.format("Итого (до скидки): %.2f руб.%n", base));
        if (discountStrategy != null) sb.append(String.format("Применена скидка: %s%n", discountStrategy.getName()));
        double finalCost = discountStrategy != null ? discountStrategy.apply(base, this) : base;
        sb.append(String.format("К ОПЛАТЕ: %.2f руб. | %d ккал.%n", finalCost, calculateCalories()));
        return sb.toString();
    }

    // выводим готовую строку уже вне synchronized, чтобы не держать монитор
    public void printReceipt() {
        String receipt = formatReceipt();
        System.out.print(receipt);
    }
}