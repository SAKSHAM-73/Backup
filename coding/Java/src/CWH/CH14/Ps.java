package CH14;

import java.util.Scanner;
class MaxTriesException extends Exception {
    @Override
    public String toString(){return "Max tries reached";}
    @Override
    public String getMessage(){return "Max tries reached";}
    }

public class Ps {
    public static void Exc(int a) throws MaxTriesException{
        if (a>=5)
            throw new MaxTriesException();
    }
    public static void main(String[] args) {
//        int a=9    syntax error
//        int remainder=90/4;   logical error (/ in place of %)
//        int a=5/0;    runtime error
        Scanner sc=new Scanner(System.in);
        try{
            int a=555/9;
        }
        catch(IllegalArgumentException e){
            System.out.println("HeHe");
        }
        catch (ArithmeticException e){
            System.out.println("HaHa");
        }
        int counter=0;
        int [] marks={12,56,89,67,45};
        while(counter<5){counter++;
            System.out.println("Enter Index");
            int index=sc.nextInt();
            try{
                System.out.println("Value at Index:"+marks[index]);
                break;
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        }
        if(counter>=5)
        {
            try{
                throw new MaxTriesException();
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            try{
                Exc(counter);}
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }
}
