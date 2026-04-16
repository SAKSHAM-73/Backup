package CH2;
import java.util.Scanner;
public class Ps
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //2
        System.out.println("Enter");
        char g = sc.nextLine().charAt(0);
        g = (char) (g + 8);
        System.out.println(g);
        System.out.println("After Decrypting");
        g = (char) (g - 8);
        System.out.println(g);
        //3
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println(n > 8);
        //4
        System.out.println("Enter V,U,a,S");
        int v = sc.nextInt();
        int u = sc.nextInt();
        int a = sc.nextInt();
        int s = sc.nextInt();
        double f = ((v * v) - (u * u)) / (2.0 * a * s);
        System.out.println(f);

    }
}
