package CH1;
import java.util.Scanner;
public class Ps1
{
    public static void main(String[] args)
    {
        //1
        int a=1;
        int b=5;
        int c=4;
        System.out.println(a+b+c);
        //2
        int m1=91;
        int m2=51;
        int m3=31;
        double cgpa =(m1+m2+m3)/30.0;
        System.out.println(cgpa);
        //3
        System.out.println("Please enter your name ");
        Scanner obj=new Scanner(System.in);
        String n=obj.nextLine();
        System.out.println("Hello "+n+", have a good day");
        //4
        System.out.println("PLease enter distance in KM");
        double k= obj.nextDouble();
        double m=(k/1.609);
        System.out.println("Distance in miles : "+m);
        //5
        System.out.println("Please enter a no.");
        boolean a1=obj.hasNextInt();
        System.out.println("Your input is "+a1);



    }

}
