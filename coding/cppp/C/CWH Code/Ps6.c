#include <stdio.h>
void address(int a)                                                     //2
{                                                     //2
    printf("Address of %d :%u",a,&a);                                                     //2

}                                                     //2
void ten(int *a)                                                      //3
{                                                      //3
    *a=10*(*a);                                                      //3
}                                                      //3
int sum(int a,int b){                                                      //4
    return a+b;                                                      //4
}                                                      //4
float Average(int a,int b){                                                      //4
    return (a+b)/2.0;                                                      //4
}                                                      //4
void false_ten(int a)
{
    a*=10;
}
void main(){
     int x=5;int *y=&x;                                                     //1
    printf("Address of X:%u\n",y );                            //1
    printf("Address of X:%u\n",&x );                                 //1
    printf("Value of X:%d\n",*y);                                                     //1
    printf("Value of X:%d\n",*&x);                                                     //1
    int i=9;                                                   //2
    printf("Address of I:%u\n",&i);                                                   //2
    address(i);                                                    //2
    printf("Address of I:%u\n",&i);                                                     //2
    ten(&i);                                                     //3
    printf("Value of I after increment:%d\n",i);                                                      //3
    printf("Sum of two number:%d\n",sum(x,i));ten(&x);                                                  //4
    printf("Average of two nos.:%f\n",Average(x,i));                                                  //4
    int *j=&i;
    int **k=&j;
    printf("%d\n",**k);
    false_ten(i);
    printf("Value of I after false increment:%d\n",i);
}