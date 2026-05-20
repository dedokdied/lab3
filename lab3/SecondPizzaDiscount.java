// скидка 15%, если в заказе от 2 пицц
public class SecondPizzaDiscount implements DiscountStrategy {
    @Override
    public double apply(double baseCost, Order order) {
        if (order.getPizzaCount() >= 2) return baseCost * 0.85;
        return baseCost;
    }
    @Override public String getName() { return "Скидка на вторую пиццу (15%)"; }
}