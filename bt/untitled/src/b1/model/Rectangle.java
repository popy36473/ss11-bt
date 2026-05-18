package b1.model;

public class Rectangle extends Shape implements Drawable{
    private Double width;
    private Double height;

    public Rectangle(String name, Double width, Double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return (width+height)*2;
    }

    @Override
    public void draw() {
        System.out.println("Đang vẽ hình chữ nhât");
    }
}
