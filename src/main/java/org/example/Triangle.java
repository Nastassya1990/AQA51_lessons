package org.example;

public class Triangle
        implements Figure, Colorable {

    private double a;
    private double b;
    private double c;

    private String fillColor;
    private String borderColor;

    public Triangle(double a, double b, double c,
                    String fillColor, String borderColor) {

        this.a = a;
        this.b = b;
        this.c = c;

        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {

        double p = (a + b + c) / 2;

        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double calculatePerimeter() {
        return a + b + c;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}