abstract class Shape{
    abstract double area();
    public void printArea(){
        System.out.println("Area "+area());
    }
}

class Circle extends Shape{
    private double r;

    public Circle(double r){
        this.r =r;
    }

    double area(){
        return Math.PI * r * r;
    }
}

public class AbstractDemo{
    public static void main(String[]args){
        Shape c = new Circle(5);
        c.printArea();

    }
}
