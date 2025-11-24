package Creational.Factory.lamlaishape;

import Creational.Factory.lamlaishape.type.circle;
import Creational.Factory.lamlaishape.type.rectangle;
import Creational.Factory.lamlaishape.type.triangle;

public class shapefactory {
    public shape createShape2(shapetype shapeType, String brush, String paper, String frame){
        switch (shapeType){
            case CIRCLE:
                return new circle(brush, paper, frame);
                case RECTANGLE:
                return new rectangle(brush, paper, frame);
            case TRIANGLE:
                return new triangle(brush, paper, frame);
        }
        return null;
    }
}
