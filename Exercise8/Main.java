package Exercise8;


public class Main {

    public static void main(String[] args) {

        System.out.println("Shape---------------------");
        Shape shape1 = new Shape();
        System.out.println(shape1.toString());
        shape1.setColor("red");
        shape1.setFilled(false);
        System.out.println("Color: " + shape1.getColor());
        System.out.println("Filled: " + shape1.isFilled());
        System.out.println(shape1.toString());


        System.out.println("\nCircle------------------");
        Circle circle1 = new Circle();
        System.out.println(circle1.toString());
        Circle circle2 = new Circle(5);
        System.out.println(circle2.toString());
        System.out.println("Radius: " + circle2.getRadius());
        System.out.println("Area: " + circle2.getArea());
        System.out.println("Perimeter: " + circle2.getPerimeter());
        Circle circle3 = new Circle(3, "blue", false);
        System.out.println(circle3.toString());
        circle3.setRadius(4);
        System.out.println("New Radius: " + circle3.getRadius());
        System.out.println("New Area: " + circle3.getArea());


        System.out.println("\nRectangle-------------------------");
        Rectangle rectangle1 = new Rectangle();
        System.out.println(rectangle1.toString());
        Rectangle rectangle2 = new Rectangle(5, 10);
        System.out.println(rectangle2.toString());
        System.out.println("Width: " + rectangle2.getWidth());
        System.out.println("Length: " + rectangle2.getLength());
        System.out.println("Area: " + rectangle2.getArea());
        System.out.println("Perimeter: " + rectangle2.getPerimeter());

        Rectangle rectangle3 = new Rectangle(4, 8, "yellow", true);
        System.out.println(rectangle3.toString());
        rectangle3.setWidth(6);
        rectangle3.setLength(12);
        System.out.println("New Width: " + rectangle3.getWidth());
        System.out.println("New Length: " + rectangle3.getLength());
        System.out.println("New Area: " + rectangle3.getArea());


        System.out.println("\nSquare-----------------------------------");
        Square square1 = new Square();
        System.out.println(square1.toString());
        Square square2 = new Square(5);
        System.out.println(square2.toString());
        System.out.println("Side: " + square2.getSide());
        System.out.println("Area: " + square2.getArea());
        System.out.println("Perimeter: " + square2.getPerimeter());
        Square square3 = new Square(7, "black", false);
        System.out.println(square3.toString());
        square3.setSide(10);

        System.out.println("New Side: " + square3.getSide());
        System.out.println("New Width: " + square3.getWidth());
        System.out.println("New Length: " + square3.getLength());
        System.out.println("New Area: " + square3.getArea());
        System.out.println("New Perimeter: " + square3.getPerimeter());
    }
}
