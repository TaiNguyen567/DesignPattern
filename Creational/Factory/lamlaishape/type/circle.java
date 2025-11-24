package Creational.Factory.lamlaishape.type;

import Creational.Factory.lamlaishape.shape;

public class circle extends shape {
    public circle(String brush, String paper, String frame) {
        super(brush, paper, frame);
    }

    @Override
    public String draw() {
        return super.draw() + "Circle";
    }
}
