package Behavioral.Strategy.Duck;

public class BBQ_Duck extends Duck{
    @Override
    public void display() {
        System.out.println("Vit quay Bac Kinh Lasan");
        performFly();
        performQuack();
        swim();
        System.out.println("Chúc ngon ... ");
    }
}
