// заказ готовится на кухне
public class PreparingState implements OrderState {
    @Override public OrderState next(Order order) { return new DeliveringState(); }
    @Override public String getDescription() { return "Готовится"; }
}