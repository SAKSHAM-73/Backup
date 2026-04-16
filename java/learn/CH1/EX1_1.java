// package CH1;
import java.util.Scanner;


public class EX1_1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to boards marks calculator");
        System.out.println("Please enter your marks in all 5 subjects");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        double per = (a + b +c +d + e) / 5.0;
        System.out.println("Here is your Result :" + per + '%');

    }
}
