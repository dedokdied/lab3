// интерфейс для расчета скидки, чтобы потом легко добавлять новые
public interface DiscountStrategy {
    // применяет скидку к базовой стоимости
    double apply(double baseCost, Order order);
    // возвращает название акции для вывода
    String getName();
}