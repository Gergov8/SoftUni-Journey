package JAVA_OOP.LESSONS.Polymorphism_05.Shapes_02;

public class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
        calculatePerimeter();
        calculateArea();
    }


    public final double getRadius() {
        return radius;
    }

    @Override
    public void calculatePerimeter() {
        double circlePerimeter =  2 * Math.PI * radius;
        super.setPerimeter(circlePerimeter);
    }

    @Override
    public void calculateArea() {
        double circleArea = Math.PI * (radius * radius);
        super.setArea(circleArea);
    }
}
