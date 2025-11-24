package Structural.Decorator.B1;

public class Bieuthucdecorator extends Bieuthuc{
    Bieuthuc bt;

    public Bieuthucdecorator(Bieuthuc bt) {
        this.bt = bt;
    }

    @Override
    public float giaTri() {
        return bt.giaTri();
    }

    @Override
    public String bieuthuc() {
        return bt.bieuthuc();
    }
}
