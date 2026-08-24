//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("--------------------------------- Shape Main ---------------------------------");
        System.out.println();
        System.out.println("First shape object: ");
        Shape shape = new Shape("red", true);
        System.out.println(shape.toString());
        System.out.println();
        System.out.println("Changing the color: ");
        shape.setColor("blue");
        System.out.println("new Shape color: " + shape.getColor());

        System.out.println();
        System.out.println("Changing the filling status: ");
        shape.setFilled(false);
        System.out.println("Is shape filled? " + shape.isFilled());
        System.out.println();

        Shape shape2 = new Shape("red", true);
        System.out.println("Second shape object: ");
        System.out.println(shape2);
        Shape shape3 = new Shape("green", false);
        System.out.println("Third shape object: ");
        System.out.println(shape3);
        Shape shape4 = new Shape("purple", true);
        System.out.println("Forth shape object: ");
        System.out.println(shape4);
        Shape shape5 = new Shape("black", false);
        System.out.println("Fifth shape object: ");
        System.out.println(shape5);
        System.out.println();

        System.out.println("--------------------------------- Circle Main ---------------------------------");
        System.out.println();
        System.out.println("First Circle object: ");
        Circle circle1 = new Circle();
        System.out.println(circle1);

        System.out.println();

        Circle circle2 = new Circle(2, "blue", true);
        System.out.println(circle2);
        System.out.println("Circle 2 radius: " + circle2.getRadius());
        System.out.println();
        Circle circle3 = new Circle(3, "green", false);
        System.out.println(circle3);
        System.out.println("Circle 3 Area: " + circle2.getArea());
        System.out.println();

        Circle circle4 = new Circle(4, "yello", true);
        System.out.println(circle4);
        System.out.println("Circle 4 Perimeter: " + circle4.getPerimeter() );
        System.out.println();
        Circle circle5 = new Circle(5, "gray", false);
        System.out.println("Circle 5: ");
        System.out.println(circle5);

        System.out.println();
        System.out.println("--------------------------------- Rectangle Main ---------------------------------");
        System.out.println();

        System.out.println("First Rectangle object: ");
        Rectangle rectangle1 = new Rectangle();
        System.out.println(rectangle1);

        System.out.println();

        System.out.println();
        System.out.println("Rectangle 2: ");
        Rectangle rectangle2 = new Rectangle(2, 3);
        System.out.println(rectangle2);
        System.out.println("Rectangle 2 width: " + rectangle2.getWidth());
        System.out.println("Rectangle 2 length: " + rectangle2.getLength());
        rectangle2.setLength(1);
        rectangle2.setWidth(1);
        System.out.println("Rectangle 2 after modification: ");
        System.out.println(rectangle2);
        System.out.println();
        Rectangle rectangle3 = new Rectangle(3, 4, "green", false);
        System.out.println(rectangle3);
        System.out.println("Rectangle 3 Area: " + rectangle3.getArea());
        System.out.println();

        Rectangle rectangle4 = new Rectangle(4, 5, "yello", true);
        System.out.println(rectangle4);
        System.out.println("Rectangle 4 Perimeter: " + rectangle4.getPerimeter() );
        System.out.println();
        Rectangle rectangle5 = new Rectangle(5, 6, "gray", false);
        System.out.println("Rectangle 5: ");
        System.out.println(rectangle5);

        System.out.println();
        System.out.println("--------------------------------- Square Main ---------------------------------");
        System.out.println();

        System.out.println("First Square object: ");
        Square square1 = new Square();
        System.out.println(square1);

        System.out.println();

        System.out.println();
        System.out.println("Square 2: ");
        Square square2 = new Square(2);
        System.out.println(square2);
        System.out.println("Square 2 side: " + square2.getSide());
        square2.setSide(10);
        System.out.println("Square 2 after modification: ");
        System.out.println(square2);
        System.out.println();
        Square square3 = new Square(3);
        System.out.println(square3);
        System.out.println("Square 3 Area: " + square3.getArea());
        System.out.println();

        Square square4 = new Square(4);
        System.out.println(square4);
        System.out.println("Square 4 Perimeter: " + square4.getPerimeter() );
        System.out.println();
        Square square5 = new Square(5);
        System.out.println("Square 5: ");
        System.out.println(square5);






    }
}