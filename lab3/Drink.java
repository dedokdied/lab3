// напиток, реализует тот же интерфейс, но пицц не содержит
public class Drink implements OrderItem {
    private final String name;
    private final double cost;
    private final int calories;

    public Drink(String name, double cost, int calories) {
        this.name = name;
        this.cost = cost;
        this.calories = calories;
    }

    @Override public double getCost() { return cost; }
    @Override public int getCalories() { return calories; }
    @Override public String getName() { return name; }
    @Override public int getPizzaCount() { return 0; } // напиток не считается пиццей
}