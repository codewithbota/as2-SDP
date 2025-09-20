package factorymethod;

import drinks.Tea;
import drinks.Drink;

public class TeaFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Tea();
    }
}
