import factorymethod.*;
import abstractfactory.*;
import drinks.Drink;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Factory Method Demo ---");
        DrinkFactory coffeeFactory = new CoffeeFactory();
        Drink coffee = coffeeFactory.createDrink();
        coffee.prepare();

        DrinkFactory teaFactory = new TeaFactory();
        Drink tea = teaFactory.createDrink();
        tea.prepare();

        System.out.println("\n--- Abstract Factory Demo ---");
        AbstractDrinkFactory hotFactory = new HotDrinkFactory();
        Drink hotCoffee = hotFactory.createCoffee();
        Drink hotTea = hotFactory.createTea();
        hotCoffee.prepare();
        hotTea.prepare();

        AbstractDrinkFactory coldFactory = new ColdDrinkFactory();
        Drink coldCoffee = coldFactory.createCoffee();
        Drink coldTea = coldFactory.createTea();
        coldCoffee.prepare();
        coldTea.prepare();
    }
}

