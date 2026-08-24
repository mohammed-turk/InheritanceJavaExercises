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
    }

    @Override
    public double getArea(){
        return getSide() * getSide();
    }

    @Override
    public double getPerimeter(){
        return getSide() * 4;
    }


    @Override
    public String toString() {
        return "A square with side = " + getClass() + " which is " + super.toString();
    }
}
