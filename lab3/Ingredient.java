// обычный ингредиент, данные не меняются после создания
public class Ingredient {
    private final String name;
    private final double cost;
    private final int calories;

    public Ingredient(String name, double cost, int calories) {
        this.name = name;
        this.cost = cost;
        this.calories = calories;
    }

    public String getName() { return name; }
    public double getCost() { return cost; }
    public int getCalories() { return calories; }
}