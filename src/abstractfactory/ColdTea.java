package abstractfactory;

import drinks.Drink;

public class ColdTea implements Drink {
    @Override
    public void prepare() {
        System.out.println("Preparing a cold tea.");
    }
}
