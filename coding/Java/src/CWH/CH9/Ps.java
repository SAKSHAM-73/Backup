package CH9;
import java.util.*;
class Cylinder {
    int rad;int height;
    int radc;int heigghtc;

    void setRad() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius Of Cylinder");
        rad = sc.nextInt();
    }

    void setHei() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Height Of Cylinder");
        height = sc.nextInt();
    }

    int getRad() {
        return rad;
    }

    int getHeight() {
        return height;
    }
    public Cylinder(int a,int b)
    {
        radc=a;
        heigghtc=b;
    }
}
class Square
    {
        int side;
        Square()
        {
            side=10;
        }
        Square(int a)
        {
            side=a;
        }
        void setSide()
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter Side Of Square");
            side=sc.nextInt();
        }

        int getSide(){return side;}
}
public class Ps
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Radius and Height Of Cylinder");
        int r=sc.nextInt();
        int h= sc.nextInt();
        Cylinder ob=new Cylinder(r,h);
        Cylinder obj=new Cylinder(1,1);
        obj.setRad();obj.setHei();
        System.out.println("Volume:"+(3.14*obj.getRad()*obj.getHeight()*obj.getRad()));
        System.out.println("Surface Area:"+(3.14*2*obj.getHeight()*obj.getRad()));
        Square obje=new Square();
        System.out.println("Area:"+obje.side*obje.side);
        obje.setSide();
        System.out.println("Enter side of square");
        int s= sc.nextInt();
        System.out.println("Area:"+obje.side*obje.side);
        Square object=new Square(s);
        System.out.println("Area:"+object.getSide()* object.getSide());


    }
}
