package org.example;

public interface Figure {
    double calculateArea();

    double calculatePerimeter();

    default double getPerimeter() {
        return calculatePerimeter();
    }

    default void printInfo() {
        System.out.println("Площадь: " + calculateArea());
        System.out.println("Периметр: " + getPerimeter());
    }
}

