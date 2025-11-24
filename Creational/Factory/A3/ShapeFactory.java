package Creational.Factory.A3;

import Creational.Factory.A3.shape.Rectangle;
import Creational.Factory.A3.shape.Circle;
import Creational.Factory.A3.shape.Triangle;

public class ShapeFactory {
    public Shape createShape(ShapeType shapeType, String brush, String paper, String frame){

        switch (shapeType){
            case RECTANGLE -> {
                return new Rectangle(brush, paper, frame);
            }
            case TRIANGLE -> {
                return new Triangle(brush, paper, frame);
            }
            case CIRCLE -> {
                return new Circle(brush, paper, frame);
            }
        }
        return null;
    }
}
