package b1.model;

import b1.presentation.Main;

public class Circle extends Shape implements Drawable {
    public Double radius;

    public Circle(String name, Double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Đang vẽ hình tròn");
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return  2 * Math.PI * radius;
    }

}
