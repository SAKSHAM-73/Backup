package CH6;
import java.util.Scanner;
public class Ps
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        //1
        float [] a1=new float[5];
        float s1=0.0f;
        System.out.println("Enter 5 nos");
        for(int i1=0;i1<a1.length;i1++)
        {
            a1[i1] = obj.nextFloat();
            s1=s1+a1[i1];
        }
        System.out.println("Sum ="+s1);
        //2 Method 1
        int []a2={12,45,65,99,87,67,45,109,12};
        System.out.println("Enter no to be searched");
        int n2= obj.nextInt();
        int k2=0;
        for(int i2=0;i2< a2.length;i2++)
        {
            if(a2[i2]==n2)
            {
                System.out.println("Entry found");
                k2++;
                break;
            }
        }
        if(k2==0)
            System.out.println("Entry not found");
        //2 Method 2
        int []a2_2={12,45,65,99,87,67,45,109,13};
        System.out.println("Enter no to be searched");
        int n2_2= obj.nextInt();
        int k2_2=0;
        for(int i2_2=0;i2_2< a2_2.length;i2_2++)
        {
            if(a2_2[i2_2]==n2_2)
                k2_2++;
        }
        if(k2_2!=0)
            System.out.println("Entry  found "+k2_2+" times");
        else
            System.out.println("Entry not found");
        //3
        int []pm3={45,98,89,67,85,100,34,67,93,78};
        double s3=0.0;
        for (int element:pm3)
            s3=s3+element;
        double avg3=s3/ pm3.length;
        System.out.println("Average :"+avg3);
        //4
        System.out.println("Enter 2 matrices for addition of order 2X3");
        System.out.println("Enter first matrix's 6 elements");
        int [][]m14=new int[2][3];
        int [][]m24=new int[2][3];
        int [][]m34=new int[2][3];
        for(int i4=0;i4< m14.length;i4++)
        {
            for(int j4=0;j4<m14[i4].length;j4++)
                m14[i4][j4]= obj.nextInt();
        }
        System.out.println("Enter second matrix's 6 elements");
        for(int i42=0;i42< m24.length;i42++)
        {
            for(int j42=0;j42<m24[i42].length;j42++)
                m24[i42][j42]= obj.nextInt();
        }
        for(int i43=0;i43< m34.length;i43++)
        {
            for(int j43=0;j43<m34[i43].length;j43++)
            {
                m34[i43][j43]=m14[i43][j43]+m24[i43][j43];
                System.out.print(m34[i43][j43]+" ");
            }
            System.out.println();
        }
        //5
        int [] a5={1,21,3,5,67,81};
        int l5= a5.length;
        int n5=Math.floorDiv(l5,2);//Returns the greatest integer of l5/2=>[l5/2]
        int temp;
        for (int i5=0;i5<n5;i5++)
        {
            temp=a5[i5];
            a5[i5]=a5[l5-i5-1];
            a5[l5-i5-1]=temp;
        }
        for(int x5:a5)
            System.out.println(x5+" ");
        //5 For 2D Array
        int [][] a={{10,11,12,13},{20,21,22,23},{30,31,32,33}};
        int tem;
        for(int i=1;i<=a.length;i++)
        {
            for(int j=1;j<=a[i-1].length/2;j++)
            {
                tem=a[i-1][j-1];
                a[i-1][j-1]=a[i-1][a[i-1].length-j];
                a[i-1][a[i-1].length-j]=tem;

            }

        }
        for(int I=1;I<= a.length/2;I++)
        {
            for(int J=0;J<a[I].length;J++)
            {
                tem=a[I-1][J];
                a[I-1][J]=a[a.length-I][J];
                a[a.length-I][J]=tem;
            }
        }
        System.out.println(a[0][0]+" "+a[0][1]+" "+a[0][2]+" "+a[0][3]);
        System.out.println(a[1][0]+" "+a[1][1]+" "+a[1][2]+" "+a[1][3]);
        System.out.println(a[2][0]+" "+a[2][1]+" "+a[2][2]+" "+a[2][3]);

        //6
        int [] a6={1,21,3,5090,67,81};
        int max6=Integer.MIN_VALUE;
        for(int x6:a6)
        {
            if(x6>max6)
                max6=x6;
        }
        System.out.println("Maximum is= "+max6);
        //7
        int [] a7={1,21,3,5090,67,81};
        int min7=Integer.MAX_VALUE;
        for(int x7:a7)
        {
            if(x7<min7)
                min7=x7;
        }
        System.out.println("Minimum is= "+min7);
        //8
        int [] a8={1,2,3,5,9,67,81};
        int k8=0;int c8=0;
        for (int i8=1;i8<a8.length;i8++ )
        {
            if(a8[i8]>a8[i8-1])
            {}
            else
                k8++;
            if(a8[i8]<a8[i8-1])
            {}
            else
                c8++;
        }
        if(k8!=0&&c8!=0)
            System.out.println("Not Sorted");
        else
            System.out.println("Sorted");
    }
}
