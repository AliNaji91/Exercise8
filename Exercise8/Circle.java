package Exercise8;

public class Circle extends Shape{
    private double radius;

    public Circle(){

    }
    public Circle(double radius){
       this.radius=radius;
    }
    public Circle(double radius,String color,boolean filled){
        super(color, filled);
        this.radius=radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double raddius) {
        this.radius = raddius;
    }

    public double getArea(){
        return 3.14 * radius * radius;
    }
    public double getPerimeter() {
        return 2 * 3.14 * radius;
    }

    public String toString() {
        return "A Circle with radius=" + radius
                + ", which is a subclass of " + super.toString();
    }
}
