package abstractfactory;

import drinks.Drink;

public class ColdDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createCoffee() {
        return new ColdCoffee();
    }

    @Override
    public Drink createTea() {
        return new ColdTea();
    }
}
