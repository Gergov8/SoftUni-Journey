package JAVA_OOP.LESSONS.Polymorphism_05.Shapes_02;

public class Rectangle extends Shape {
    private double height;
    private double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
        calculateArea();
        calculatePerimeter();
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public void calculatePerimeter() {
        double perimeter = 2 * (height + width);
        super.setPerimeter(perimeter);
    }

    @Override
    public void calculateArea() {
        double area =  height * width;
        super.setArea(area);
    }
}
