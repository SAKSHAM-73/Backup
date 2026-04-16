package CH4;
import java.util.Scanner;
public class Ps
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
       //2
        System.out.println("Hello,\nPlease enter your 3 subs marks");
        int a=obj.nextInt();
        int b=obj.nextInt();
        int c=obj.nextInt();

        double d=((a+b+c)/3.0);
        if(d>=40.0)
        {
            if (a >= 33 && b >= 33 && c >= 33)
                System.out.println("Congratulations \nPassed in all three Subjects");
            else
                System.out.println("Sorry \nYou failed minimum cutoff per sub of 33");
        }
        else
            System.out.println("Sorry \nYou failed to secure 40% Aggregate");
        //3
        System.out.println("WELCOME TO EMPLOYEE TAX CALCULATOR\nPlease enter your Salary");
        int s= obj.nextInt();
        double tax ;
        if(s<=250000)
            tax=0.0;
        else if (s<=500000)
            tax=(5.0/100.0)*(s-250000);
        else if(s<=1000000)
            tax=((20.0/100.0)*(s-500000))+(0.05*250000);
        else
            tax=((30.0/100.0)*(s-1000000))+(0.2*500000)+(0.05*250000);
        System.out.println("Your calculated tax is :Rs."+tax);
        //4
        System.out.println("Enter a single digit number 1-7");
        int n= obj.nextInt();
        switch (n)
        {
            case 1:
            {
                System.out.println("MONDAY");
                break;
            }
            case 2:
            {
                System.out.println("TUESDAY");
                break;
            } case 3:
            {
                 System.out.println("WEDNESDAY");
                 break;
            }
           case 4:
            {
                 System.out.println("THURSDAY");
                  break;
            }
            case 5:
            {
                  System.out.println("FRIDAY");
                   break;
            }
            case 6:
            {
                System.out.println("SATURDAY");
                  break;
            }
           case 7:
            {
                 System.out.println("SUNDAY");
                  break;
            }
            default:

                 System.out.println("Invalid Input");
        }
        //5
        System.out.println("Enter a Year");
        int y= obj.nextInt();
        if(y==((y/400)*400))
            System.out.println("Leap Year");
        else
            System.out.println("NOT Leap Year");
        System.out.println("THANK YOU");
        //6
        System.out.println("Enter a URL for Verification");
        String u=obj.nextLine();
        int com=u.indexOf(".com");
        int org=u.indexOf(".org");
        int in=u.indexOf(".in");
        if(com!=-1)
            System.out.println("Commercial website");
        if(org!=-1)
            System.out.println("Organisation website");
        if(in!=-1)
            System.out.println("Indian website");
        System.out.println("Thank-you");




    }

}
