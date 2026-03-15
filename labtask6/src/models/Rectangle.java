package models;

public class Rectangle extends Shape {
    public static int id = 2;

    public Rectangle(String name, String color) {
        super(name, color);
    }

    @Override
    public void printDetail() {
        System.out.println("Class: Rectangle");
        System.out.println("Name: " + name + ", Color: " + color);
    }

    public static void printDetail(int id) {
        System.out.println("Static Method (Rectangle): Rectangle ID: " + id);
    }

    @Override
    public void compareObjDetail(Shape passed) {
        System.out.println("Rectangle Object: " + this);
        System.out.println("Compared To: " + passed);
    }

    @Override
    public String toString() {
        return "Rectangle{name='" + name + "', color='" + color + "'}";
    }
}
