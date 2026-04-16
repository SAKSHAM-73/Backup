#include <stdio.h>
void main(){
    int x=5;int *y=&x;
    printf("Address of X:%u\n",&x);
    printf("Address of X:%u\n",y);
    printf("Value of X:%d\n",*y);
    printf("Address of X:%d\n",*&x);
}