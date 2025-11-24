package Structural.beverage;

public class Soy extends CondimentDecorator {
    public Soy(String description, Beverage beverage) {
        super(description, beverage);
    }

    @Override
    public String getDescription() {
        return super.getDescription() +" "+ this.description;
    }

    @Override
    public int cost() {
        return super.cost + 10;
    }
}
