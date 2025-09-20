package abstractfactory;

import drinks.Drink;

public class HotDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createCoffee() {
        return new HotCoffee();
    }

    @Override
    public Drink createTea() {
        return new HotTea();
    }
}

