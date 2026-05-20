// интерфейс для элементов заказа
public interface OrderItem {
    // возвращает цену элемента
    double getCost();
    // возвращает калорийность элемента
    int getCalories();
    // возвращает название для вывода
    String getName();
    // сколько пицц в этом элементе (для напитков будет 0)
    int getPizzaCount();
}