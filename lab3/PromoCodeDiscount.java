// простая скидка по проценту
public class PromoCodeDiscount implements DiscountStrategy {
    private final double percent;
    public PromoCodeDiscount(double percent) { this.percent = percent; }

    @Override
    public double apply(double baseCost, Order order) {
        return baseCost * (1.0 - percent / 100.0);
    }
    @Override public String getName() { return String.format("Промокод %.0f%%", percent); }
}