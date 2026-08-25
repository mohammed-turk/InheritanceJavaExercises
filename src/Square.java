public class Square extends Rectangle{
    public Square(){}

    public Square(double side){
        super.setLength(side);
    }

    public Square(double side, double width, double length, String color, boolean filled){
        super(width,length,color, filled);
        super.setLength(side);
    }

    public double getSide(){
        return super.getLength();
    }

    public void setSide(double side){
        super.setLength(side);
        super.setWidth(side);
    }


    public double getArea(){
        return super.getArea();
    }

    public double getPerimeter(){
        return super.getPerimeter();
    }


    @Override
    public String toString() {
        return "A square with side = " + getClass() + " which is " + super.toString();
    }
}
