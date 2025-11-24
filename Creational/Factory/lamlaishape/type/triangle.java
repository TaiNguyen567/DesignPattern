package Creational.Factory.lamlaishape.type;

import Creational.Factory.lamlaishape.shape;

public class triangle extends shape {
    public triangle(String brush, String paper, String frame) {
        super(brush, paper, frame);
    }

    @Override
    public String draw() {
        return super.draw() + "Triangle";
    }
}
