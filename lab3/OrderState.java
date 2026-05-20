// состояние заказа, определяет куда переходить дальше
public interface OrderState {
    // возвращает следующее состояние
    OrderState next(Order order);
    // возвращает текстовое описание статуса
    String getDescription();
}