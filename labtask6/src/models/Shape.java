package models;

import java.util.ArrayList;
import java.util.List;

public class Shape {
    public static int id = 0;
    protected String name;
    protected String color;

    public Shape(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void printDetail() {
        System.out.println("Class: Shape");
        System.out.println("Name: " + name + ", Color: " + color);
    }

    public static void printDetail(int id) {
        System.out.println("Static Method (Shape): Shape ID: " + id);
    }

    public void compareObjDetail(Shape passed) {
        System.out.println("Current Object: " + this);
        System.out.println("Passed Object: " + passed);
    }

    public static Shape getShapeByName(List<Shape> shapes, String name) {
        for (Shape shape : shapes) {
            if (shape.name.equalsIgnoreCase(name)) {
                return shape;
            }
        }
        return null;
    }

    public static List<Shape> getShapeListByColor(List<Shape> shapes, String color) {
        List<Shape> result = new ArrayList<>();
        for (Shape shape : shapes) {
            if (shape.color.equalsIgnoreCase(color)) {
                result.add(shape);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Shape{name='" + name + "', color='" + color + "'}";
    }
}
