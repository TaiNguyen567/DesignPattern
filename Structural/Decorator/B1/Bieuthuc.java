package Structural.Decorator.B1;

public abstract class Bieuthuc {
    public abstract float giaTri();
    public abstract String bieuthuc();

    @Override
    public String toString() {
        return bieuthuc() + "=" + giaTri();
    }
}
