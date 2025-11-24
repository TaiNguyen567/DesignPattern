package Behavioral.Strategy.Duck;

public class SQuack implements QuackBehavior{

    @Override
    public void quack() {
        System.out.println("Mot hai ba ...");
    }
}
