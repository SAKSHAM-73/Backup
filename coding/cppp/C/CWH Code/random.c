#include<stdio.h>
#include<stdlib.h>
int main()
{
   int rnumber;
   rnumber=rand();
   int round=0;
   int control=0;
   printf("Guess The Number\n");
   do{
    int i;
    printf("Enter your choice\n");
    scanf("%d",&i);
    if(i==rnumber)
    {
        printf("You WON!! On %d round\n",round);
        control++;
        break;
    }
    else if(i<rnumber)
    printf("Higher\n");
    else
    printf("Lower\n");
    round++;
    
    }while(round<15);
    if(control==0)
       {printf("YOU LOST!!\n");}


    return 0;
}
