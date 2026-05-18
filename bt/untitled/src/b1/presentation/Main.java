package b1.presentation;

import b1.model.Circle;
import b1.model.Drawable;
import b1.model.Rectangle;
import b1.model.Shape;

public class Main {
    public static void main(String[] args) {
        Shape [] shapes = new Shape[2];

        shapes [0] = new Rectangle("Hình chữ nhật",5.0,10.0);
        shapes [1] = new Circle("Hình tròn",3.0);

        for (Shape shape : shapes) {
            shape.displayInfo();
            ((Drawable) shape).draw();
            System.out.println("--------------------");
        }
    }
}
