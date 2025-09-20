package abstractfactory;

import drinks.Drink;

public class HotCoffee implements Drink {
    @Override
    public void prepare() {
        System.out.println("Preparing a hot coffee.");
    }
}
