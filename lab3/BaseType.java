// типы теста для пиццы, константы
public enum BaseType {
    THIN("Тонкое", 50.0, 150),
    THICK("Толстое", 60.0, 200),
    CHEESE_CRUST("С сырным бортом", 90.0, 280);

    private final String name;
    private final double cost;
    private final int calories;

    BaseType(String name, double cost, int calories) {
        this.name = name;
        this.cost = cost;
        this.calories = calories;
    }

    // возвращаем имя теста
    public String getName() { return name; }
    // возвращаем базовую цену
    public double getCost() { return cost; }
    // возвращаем базовые калории
    public int getCalories() { return calories; }
}