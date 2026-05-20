import java.util.ArrayList;
import java.util.List;

// помогает собирать пиццу по шагам
public class PizzaBuilder {
    private String name;
    private BaseType base;
    private final List<Ingredient> ingredients = new ArrayList<>();

    public PizzaBuilder setName(String name) { this.name = name; return this; }
    public PizzaBuilder setBase(BaseType base) { this.base = base; return this; }
    public PizzaBuilder addIngredient(Ingredient ingredient) { ingredients.add(ingredient); return this; }

    // создает пиццу, проверяя обязательные поля
    public Pizza build() {
        if (name == null || base == null) throw new IllegalStateException("необходимо указать название и тип основы");
        return new Pizza(name, base, ingredients);
    }
}