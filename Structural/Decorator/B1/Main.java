package Structural.Decorator.B1;

public class Main {
    public static void main(String[] args) {
        Bieuthuc bt = new Bieuthucdongian(1);
        bt = new Cong(bt,3);
        System.out.println(bt.toString());
    }
}
