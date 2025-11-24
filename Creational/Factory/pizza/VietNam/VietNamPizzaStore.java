package Creational.Factory.pizza.VietNam;

import Creational.Factory.pizza.Pizza;
import Creational.Factory.pizza.PizzaStore;
import Creational.Factory.pizza.PizzaType;

public class VietNamPizzaStore extends PizzaStore {
    @Override
    public Pizza createPizza(PizzaType type) {
        switch (type)  {
            case HAISAN ->
            {
                return new PizzaHaiSan();
            }
        }
        return new PizzaHaiSan();
    }
}
