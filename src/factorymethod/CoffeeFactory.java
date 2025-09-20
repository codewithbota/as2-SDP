package factorymethod;

import drinks.Coffee;
import drinks.Drink;

public class CoffeeFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Coffee();
    }
}
