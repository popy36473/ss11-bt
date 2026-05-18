package b1.model;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }


    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo() {
        System.out.println(" ten hình: "+name);
        System.out.println(" Diện tích "+getArea());
        System.out.println(" Chu vi: "+getPerimeter());
    }
}
