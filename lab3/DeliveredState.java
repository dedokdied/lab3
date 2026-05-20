// готов
public class DeliveredState implements OrderState {
    @Override public OrderState next(Order order) { return this; }
    @Override public String getDescription() { return "Доставлен"; }
}