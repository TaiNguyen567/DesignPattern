package Creational.Factory.A3.shape;

import Creational.Factory.A3.Shape;

public class Triangle extends Shape {
    public Triangle(String brush, String paper, String frame) {
        super(brush, paper, frame);
    }

    @Override
    public String draw() {
        return super.draw() + " Triangle";
    }
}
