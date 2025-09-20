package abstractfactory;

import drinks.Drink;

public interface AbstractDrinkFactory {
    Drink createCoffee();
    Drink createTea();
}
