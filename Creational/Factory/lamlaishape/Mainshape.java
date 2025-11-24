package Creational.Factory.lamlaishape;

public class Mainshape {
    public static void main(String[] args) {
        shape s = new shapefactory().createShape2(shapetype.CIRCLE,"bút mực","A4","Ngueoif");
        System.out.println(s.draw());
    }
}
