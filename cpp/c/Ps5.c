#include<stdio.h>
void pattern1(int n);
void star(int b);
void pattern(int n );
int sum(int n);
int fibonacchi(int n);
float gravity(int mass);
float temp(float c);
float average(int a,int b,int c);
float average(int a,int b,int c)
{
        int avg=(a+b+c)/3.0;
        return avg;
}
float temp(float c)
{
        float f=(c*9/5.0)+32;
        return f;
}
float gravity(int mass)
{
        float G=mass*9.8;
        return G;
}
int fibonacchi(int n)
{
if(n==0)
{
  return 0;
}
if(n==1)
{
  return 1;
}  
else
{
  return fibonacchi(n-1)+fibonacchi(n-2); 
}
}
int sum(int n)
{
    if (n==0)
     return 0;
    else
     return n+sum(n-1);  
}
void pattern(int n )
{     
      if (n==0)
           printf("");
      else
      {
        pattern (n-1);
         for (int j = 0; j < n; j++)
            printf("*");
         printf("\n");
      }
}
void star(int b)
{
    if(b==1)printf("*");
    else {printf("*");star(b-1);}
}
void pattern1(int n)
{
    if(n==0)
       printf("");
    else{
        pattern1(n-1);
        star (n);
        printf("\n");
        
    }   
}
void main()
{

  pattern1(5);
 pattern(5 );
   printf("%d",fibonacchi(4));


}