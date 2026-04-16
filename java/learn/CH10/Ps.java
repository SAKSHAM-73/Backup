package CH10;
class Circle{
int radius;
     Circle(int radius) {
        this.radius = radius;
    }
  double area(){return Math.PI*radius*radius; }
}
class Cylinder extends Circle{
int height;
     Cylinder(int radius,int height) {
        super(radius);
        this.height = height;
    }
    @Override
    double area(){return 2*Math.PI*radius*height;}
    double Volume(){return area()*height;}
}
class Rectangle{
    int length,breadth;
    Rectangle(int length,int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    double area(){return length*breadth;}
}
class Cuboid extends Rectangle {
    int height;
    Cuboid(int length,int breadth,int height) {
        super(length,breadth);
        this.height = height;
    }
    double volume(){return area()*height;}
    @Override
    double area(){return ((2*length*breadth)+(2*length*height)+(2*breadth*height));}

}
public class Ps {
    public static void main(String[] args) {


    Circle c=new Circle(5);
    Cylinder cy=new Cylinder(10,15);
    Rectangle r=new Rectangle(5,10);
    Cuboid cu=new Cuboid(15,8,90);
    System.out.println("Area Circle "+c.area());
    System.out.println("Area Cylinder "+cy.area());
    System.out.println("Volume Cylinder "+cy.Volume());
    System.out.println("Area Rectangle "+r.area());
    System.out.println("Area Cuboid "+cu.area());
    System.out.println("Volume Cuboid "+cu.volume());
}}
