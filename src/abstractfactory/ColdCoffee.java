package abstractfactory;

import drinks.Drink;

public class ColdCoffee implements Drink {
    @Override
    public void prepare() {
        System.out.println("Preparing a cold coffee.");
    }
}
