package com.eremin.app;

import com.eremin.geometry.shapes.Circle;
import com.eremin.geometry.shapes.Rectangle;
import com.eremin.geometry.shapes.Shape;
import com.eremin.geometry.shapes.Triangle;

public class Main {

    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4, 5);

        Circle circle1 = new Circle(8);
        System.out.println("Circle_1: diameter = " + circle1.getDiameter());
        System.out.println("Circle_1: radius = " + circle1.getRadius());

        printShapeInfo(circle);
        printShapeInfo(rectangle);
        printShapeInfo(triangle);
    }

    private static void printShapeInfo(Shape shape) {
        System.out.printf("%s: Area = %.2f, Perimeter = %.2f%n",
                shape.getType(), shape.getArea(), shape.getPerimeter());
    }
}
