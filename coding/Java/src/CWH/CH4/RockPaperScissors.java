package CH4;

import java.util.*;
public class RockPaperScissors
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        System.out.println("HELLO\nWelcome to ROCK PAPER SCISSORS");
        System.out.println("RULE\nEnter \n1 for Rock\n2 for Paper\n3 for Scissors");
        System.out.println("You choose the Game mode\n3:Best of 3\n5:Best of 5");
        System.out.println("Enter your choice");
        int gm= obj.nextInt();
        int p=0;int cp=0;
        for(int i=1;i<=gm;i++)
        {
            System.out.println("Round "+i);
            System.out.println("ROCK!!\nPAPER!!\nScissors!!\nInput");

            int uin= obj.nextInt();
            double a = Math.random();


            int cin;
            if (a<0.33)
                cin=1;
            else if(a<0.66)
                cin=2;
            else
                cin=3;
            System.out.println("Computer played :"+cin);
            if(cin==uin)
                i--;
            else if(uin==1&&cin==3||uin==2&&cin==1||uin==3&&cin==2)
                p++;
            else
                cp++;
            System.out.println("You "+p+"\n"+"Computer "+cp);
        }
        if(p>cp)
            System.out.println("YAY!!\nYou WON.");
        else
            System.out.println("Better Luck Next Time.");
    }
}
