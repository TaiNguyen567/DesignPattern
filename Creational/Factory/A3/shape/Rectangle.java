package Creational.Factory.A3.shape;

import Creational.Factory.A3.Shape;

public class Rectangle extends Shape {
    public Rectangle(String brush, String paper, String frame) {
        super(brush, paper, frame);
    }

    @Override
    public String draw() {
        return super.draw() + " Rectangle";
    }
}
