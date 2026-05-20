// начальное состояние заказа
public class AcceptedState implements OrderState {
    @Override public OrderState next(Order order) { return new PreparingState(); }
    @Override public String getDescription() { return "Принят"; }
}