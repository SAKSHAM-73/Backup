package CH8;
class Employee
{
    int salary;
    String name;
    public int getSalary()
    {
        return salary;
    }
    public String getName()
    {
        return name;
    }

    public void setName(String n)
    {
        name = n;
    }
}
class Phone
{
    public void ringing(){
        System.out.println("Ringing...");
    }
    public void vibrating(){
        System.out.println("Vibrating...");
    }
    public void calling(){
        System.out.println("Calling XYZ...");
    }
}
class Square
{
    int side;
    public int area()
    {return side*side;}
    public int perimeter()
    {return 4*side;}
}
class Rectangle
{
    int length;int breadth;
    public int area()
    {return length*breadth;}
    public int perimeter()
    {return 2*(length+breadth);}
}
class Tommy
{
   public void hit()
    {
        System.out.println("Hitting the Enemy");
    }public void run()
    {
        System.out.println("Running from the Enemy");
    }public void fire()
    {
        System.out.println("Firing at the Enemy");
    }
}
class Circle
{
    int rad;
    public double area()
    {return 3.14*rad*rad;}
    public double perimeter()
    {return 2*3.14*rad;}
}
public class Ps
{
    public static void main(String[] args)
    {
        //1
        Employee harry=new Employee();
        harry.setName("CodeWithHarry");
        harry.salary=123000;
        System.out.println(harry.getName());
        System.out.println("Salary:"+harry.getSalary());
        //2
        Phone asus=new Phone();
        asus.calling();
        asus.ringing();
        asus.vibrating();
        //3
        Square sq=new Square();
        sq.side=9;
        System.out.println("Area:"+sq.area());
        System.out.println("Perimeter:"+sq.perimeter());
        //4
        Rectangle s=new Rectangle();
        s.length=9;s.breadth=12;
        System.out.println("Area:"+s.area());
        System.out.println("Perimeter:"+s.perimeter());
        //5
        Tommy p=new Tommy();
        p.fire();
        p.hit();
        p.run();
        //6
        Circle c=new Circle();
        c.rad=12;
        System.out.println("Area:"+c.area());
        System.out.println("Perimeter:"+c.perimeter());






    }

}
