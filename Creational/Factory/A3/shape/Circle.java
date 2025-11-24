package Creational.Factory.A3.shape;

import Creational.Factory.A3.Shape;

public class Circle extends Shape {


    public Circle(String brush, String paper, String frame){
        super(brush, paper, frame);

    }
    @Override
    public String draw() {
        return super.draw() + " Circle";
    }
}
