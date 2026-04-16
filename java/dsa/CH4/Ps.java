package DSA.CH4;

public class Ps
{
    String evenOdd(int n)
    {
        if(n%2==0)
            return "Even";
        else
            return "Odd";
    }
    String eligible(int age)
    {
        if(age>=18)
            return "Eligible";
        else
            return "Not Eligible";
    }
    int max(int a,int b,int c){
        return a>b?(Math.max(a, c)):(Math.max(b, c));
    }
    int min(int a,int b,int c){
        return a<b?(Math.min(a, c)):(Math.min(b, c));
    }
    int sum(int ...v)
    {
        int sum=0;
        for(int a:v)
            sum+=a;
        return sum;
    }
    int product(int ...v)
    {
        int pro=1;
        for(int a:v)
            pro*=a;
        return pro;
    }
    void circle(int radius)
    {
        System.out.println("Circumferrence:"+(2.0*3.14*radius));
        System.out.println("Area:"+(3.14*radius*radius));
    }
    void Prime(int a)
    {
        int counter=0;
        for(int i=1;i<=a;i++)
            if(a%i==0)
                counter++;
        if(counter>2)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
    String grade(int a)
    {
      if(a>90)
          return "AA";
      else if (a>80)
          return "AB";
      else if(a>70)
          return "BB";
      else if(a>60)
          return "BC";
      else if(a>50)
          return "CD";
      else if(a>40)
          return "DD";
      else
          return "Fail";
    }
    public static void main(String[] args) {
        Ps obj=new Ps();

    }

}
