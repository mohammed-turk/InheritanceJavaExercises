public class Circle extends Shape{
    private double radius;

    public Circle(){
        radius = 1;
    };

    public Circle(double radius){
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled){
        super(color, filled);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea(){
        return 3.14 * (getRadius() * getRadius());
    }

    public double getPerimeter(){
        return 3.14 * 2 * getRadius();
    }

    @Override
    public String toString(){
        return "A Circle with radius = " + getRadius() + " which is a subclass of " + super.toString();
    }
}

