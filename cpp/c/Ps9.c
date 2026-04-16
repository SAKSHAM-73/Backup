#include<stdio.h>
#include<string.h>
typedef struct twoDVector//1
{
    int x;
    int y;
}Vector;

typedef struct Account//8
{
    char name[50];
    long accno;
    float balance;
}Acc;


typedef struct complexNos//5
{
 int real;
 float imaginary;
}Complex;
Vector sumVector(Vector a,Vector b)//2
{
   Vector c;
   c.x=a.x+b.x;
   c.y=a.y+b.y;
   return c;
}
void display(Complex arr[],int size)//6
{
   for(int i=0;i<size;i++)
   {
    printf("The Complex No:%d %fi\n",arr[i].real,arr[i].imaginary);
   }
}
int main()
{ //1
  Vector z;
   z.x=12;
   z.y=13;
  printf("%d %d",z.x,z.y);
  //2
  Vector l;
   l.x=120;
   l.y=130;
   Vector sum=sumVector(z,l);
   printf("X coordinat:%d Y coordinate:%d\n",sum.x,sum.y);
   //5
   Complex s;
   s.real=12;
   s.imaginary=34.56;
   printf("The Complex No:%d %.2fi\n",s.real,s.imaginary);
   //6
   Complex arr[2];
   for(int i=0;i<2;i++)
   {
    printf("Enter the real part followed by imaginary part:");
    scanf("%d",&arr[i].real);
    scanf("%f",&arr[i].imaginary);    
   }
   display(arr,2);
   //8
   Acc Rahul;
   strcpy(Rahul.name,"Rahul Khurrana");
   Rahul.accno=12132590;
   Rahul.balance=9989156.45;
} 



