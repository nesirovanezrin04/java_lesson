package main;

import java.util.ArrayList;
import java.util.List;

import models.Circle;
import models.Rectangle;
import models.Shape;

public class Main {
    public static void main(String[] args) {
        Shape s1 = new Shape("RectOne", "Red");
        Shape s2 = new Circle("CircleOne", "Blue");
        Shape s3 = new Rectangle("RectOne", "Red");

        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(s1);
        shapeList.add(s2);
        shapeList.add(s3);

        System.out.println("Polymorphic printDetail()");
        for (Shape shape : shapeList) {
            shape.printDetail();
            System.out.println();
        }

        System.out.println("Static printDetail(int id) ");
        Shape.printDetail(Shape.id);
        Circle.printDetail(Circle.id);
        Rectangle.printDetail(Rectangle.id);
        System.out.println();

        System.out.println("compareObjDetail ");
        s2.compareObjDetail(s3);
        System.out.println();

        System.out.println("getShapeByName ");
        Shape foundByName = Shape.getShapeByName(shapeList, "RectOne");
        System.out.println(foundByName != null ? foundByName : "No shape found.");
        System.out.println();

        System.out.println("getShapeListByColor");
        List<Shape> redShapes = Shape.getShapeListByColor(shapeList, "Red");
        for (Shape shape : redShapes) {
            System.out.println(shape);
        }
    }
}
