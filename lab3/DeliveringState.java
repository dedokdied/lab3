// заказ передан курьеру
public class DeliveringState implements OrderState {
    @Override public OrderState next(Order order) { return new DeliveredState(); }
    @Override public String getDescription() { return "В доставке"; }
}