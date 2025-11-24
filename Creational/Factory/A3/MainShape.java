package Creational.Factory.A3;

public class MainShape {
    public static void main(String[] args) {
        Shape shape = new ShapeFactory().createShape(ShapeType.RECTANGLE,"Bút mực","A4","Cây");
        System.out.println(shape.draw());
    }
}
