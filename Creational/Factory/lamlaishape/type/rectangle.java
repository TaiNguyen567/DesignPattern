package Creational.Factory.lamlaishape.type;

import Creational.Factory.lamlaishape.shape;

public class rectangle extends shape {
    public rectangle(String brush, String paper, String frame) {
        super(brush, paper, frame);
    }

    @Override
    public String draw() {
        return super.draw() + "Rectangle";
    }
}
