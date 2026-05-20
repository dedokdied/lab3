import java.util.ArrayList;
import java.util.List;

// пицца, собирает цену и калории из основы и ингредиентов
public class Pizza implements OrderItem {
    private final String name;
    private final BaseType base;
    private final List<Ingredient> ingredients;

    Pizza(String name, BaseType base, List<Ingredient> ingredients) {
        this.name = name;
        this.base = base;
        // копируем список
        this.ingredients = new ArrayList<>(ingredients);
    }

    @Override
    public double getCost() {
        // сумма цены основы и всех добавок
        double total = base.getCost();
        for (Ingredient ing : ingredients) total += ing.getCost();
        return total;
    }

    @Override
    public int getCalories() {
        // аналогично для калорий
        int total = base.getCalories();
        for (Ingredient ing : ingredients) total += ing.getCalories();
        return total;
    }

    @Override
    public String getName() {
        StringBuilder sb = new StringBuilder(name + " (Основа: " + base.getName() + ")");
        if (!ingredients.isEmpty()) {
            sb.append(", Ингредиенты: ");
            List<String> names = new ArrayList<>();
            for (Ingredient ing : ingredients) names.add(ing.getName());
            sb.append(String.join(", ", names));
        }
        return sb.toString();
    }

    @Override
    public int getPizzaCount() { return 1; } // одна пицца = 1 единица
}