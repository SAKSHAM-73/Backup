package CH3;
import java.sql.SQLOutput;
import java.util.Scanner;
public class Ps
{
    public static void main(String[] args)
    {
        //1
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a string");
        String a=obj.nextLine();
        a=a.toLowerCase();
        System.out.println("Your new String is "+a);
        //2
        System.out.println("Enter a String");
        String c= obj.nextLine();
        c= c.replace(' ','_');
        System.out.println("New String :"+c);
        //3
        System.out.println("Enter your Name");
        String n= obj.nextLine();
        String l=" Dear <|name|>, Thanks a Lot.";
        l=l.replace("<|name|>",n);
        System.out.println(l);
        //4
        System.out.println("Enter a String");
        String e= obj.nextLine();
        int f2=e.indexOf("  ");
        int f3=e.indexOf("   ");
        System.out.println("Index of Double space is"+f2);
        System.out.println("Index of 3 spaces is "+f3);
        //5
        System.out.println("Dear Harry,\n\tThis \"Java Course\" is nice.\nThanks.");

    }
}
