package CWH.CH5;

import java.util.Scanner;
public class Ps
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        //1
        for(int i1=4;i1>0;i1--)
        {
            for(int j1=i1;j1>0;j1--)
                System.out.print("*");
            System.out.println();
        }
        //2
        int s2=0;
        System.out.println("Enter n");
        int n2=obj.nextInt();
        int i2=1;
        while (i2<=n2)
        {
            s2 = s2 + (i2 * 2);
            i2++;
        }
        System.out.println("Sum "+s2);
        //3
        System.out.println("Enter a number");
        int n3= obj.nextInt();
        for (int i3=1;i3<=10;i3++)
            System.out.println(n3+" X "+i3+" = "+(n3*i3));
        //4
        for(int i4=10;i4>=1;i4--)
            System.out.println(10+" X "+i4+" = "+(10*i4));
        //5
        System.out.println("Enter a  no");
        int n5= obj.nextInt();
        double f5=1.0;
        for (int i5=1;i5<=n5;i5++)
            f5=f5*i5;
        System.out.println("Factorial= "+f5);
        //6
        System.out.println("Enter a  no");
        int n6= obj.nextInt();
        int f6=1;int i6=1;
        while(i6<=n6)
        {
            f6=f6*i6;
            i6++;
        }
        System.out.println("Factorial= "+f6);
        //7
        int i7=4;
        while (i7>=1)
        {
            int j7=i7;
            while(j7>=1)
            {
                System.out.print('*');
                j7--;
            }
            System.out.println();
            i7--;
        }
        //9
        int s8=0;
        for (int i8=1;i8<=10;i8++)
            s8=s8+(8*i8);
        System.out.println("Sum ="+s8);
        //11
        System.out.println("Enter a no");
        int n11= obj.nextInt();
        int s11=0;
        for(int i11=1;i11<=n11;i11++)
            s11=s11+(2*i11);
        System.out.println("Sum="+s11);







    }
}
