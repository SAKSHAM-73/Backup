package CH7;
import java.util.Scanner;
public class Ps
{
    static void table(int n)        //1
    {       //1
        for (int i=1;i<=10;i++)     //1
            System.out.printf("%d X %d =%d\n",n,i,(n*i));       //1
    }       //1
     static void tri(int n)          //2
     {          //2
          for(int i=1;i<=n;i++)      //2
             {      //2
                for (int j=1;j<=i;j++)      //2
                    System.out.print("*");      //2
              System.out.println();     //2
             }      //2
    }       //2
    static int sum(int n)       //3
    {           //3
        if(n==1)            //3
            return 1;           //3
        else            //3
            return n+sum(n-1);          //3
    }           //3
    static void intri(int n)          //4
    {          //4
        for(int i=n;i>0;i--)      //4
        {      //4
            for (int j=1;j<=i;j++)      //4
                System.out.print("*");      //4
            System.out.println();     //4
        }      //4
    }       //4
    static int fib(int n)       //5
    {       //5
        if(n==1||n==2)        //5
            return n-1;       //5
        else    //5
            return fib(n-1)+fib(n-2);       //5
    }       //5
    static double avg(int...array)      //6
    {       //6
        double s=0.0;           //6
        for (int x:array)       //6
            s+=x;           //6
        return s/array.length;        //6
    }           //6
    static void rec_pattern_inv(int n)      //7
    {       //7
        if (n>0)        //7
        {       //7
            for (int j = 1; j <= n; j++)            //7
                System.out.print("*");      //7
            System.out.println();       //7
            rec_pattern_inv(n - 1);           //7
        }           //7
    }           //7
    static void rec_pattern(int n)      //8
    {           //8
        if (n>0)        //8
        {       //8
            rec_pattern(n-1);       //8
            for (int j=1;j<=n;j++)      //8
                System.out.print("*");      //8
            System.out.println();       //8
        }       //8
    }       //8
    static double temp(double t)        //9
    {           //9
        return (t*(9/5.0)+32);            //9
    }           //9
    static int nat(int n)           //10
    {           //10
        int sum=0;          //10
        for (int i=1;i<=n;i++)          //10
            sum+=i;         //10
        return sum;     //10
    }           //10
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the no for table,sum,n'th fibonacci term,no rows in pattern 1 and 2");
        int a= obj.nextInt();       //1
        System.out.println("Enter temp in celcius");        //9
        double t= obj.nextDouble();         //9
        table(a);       //1
        tri(a);      //2
        System.out.println("Sum :"+sum(a));         //3
        intri(a);            //4
        System.out.printf("%d 'th term of fibonacci is %d \n",a,fib(a));     //5
        System.out.println("Average :"+avg(12,87,56,78,90,54,78,65));       //6
        rec_pattern_inv(a);             //7
        rec_pattern(a);     //8
        System.out.println("Temp in Farenheit:"+temp(t)+"`F");       //9
        System.out.println("Sum by loop:"+nat(a));         //10
    }
}
