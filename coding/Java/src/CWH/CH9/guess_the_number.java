package CH9;
import java.util.*;
class game
{
    int random;
    public static int control=0;
    int noguess=0;
    int input;
    public game()
    {
        double a=Math.random()*100;
        random=(int)a;
    }
    void setnoguess()
    {
      noguess++;
    }
    int getnoguess()
    {
        return noguess;
    }

    void takeUserInput()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        input=sc.nextInt();
    }
    void isCorrectNumber(int a)
    {
        if(a==random)
        {
            System.out.println("YOU WON");
            System.out.println("Number of tries:"+getnoguess());
            control++;
        }
        else if (a>random){
            System.out.println("Lower");}
        else{
            System.out.println("Higher");}

    }
    void Intro()
    {
        System.out.println("Guess The Number");
        System.out.println("Guess the number in  least tries");
    }


}

public class guess_the_number
{
    public static void main(String[] args)
    {
        game obj=new game();
        obj.Intro();int n=15;
        do {
            obj.setnoguess();
            obj.takeUserInput();
           obj.isCorrectNumber(obj.input);
           n--;
           if (obj.control==1)
                    break;
        }while(n>0);


    }
}
