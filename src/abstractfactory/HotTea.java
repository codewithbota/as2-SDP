package abstractfactory;

import drinks.Drink;

public class HotTea implements Drink {
    @Override
    public void prepare() {
        System.out.println("Preparing a hot tea.");
    }
}

