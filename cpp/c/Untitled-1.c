#include <stdio.h>
#include<stdlib.h>
int main()
{
 int *ptr;
 ptr=(int *)malloc(10*sizeof(int));
int *p=ptr;
 for(int i=0;i<10;i++)
 {
    scanf("%d",&(*ptr));
    ptr++;
   //  free(ptr);
 }
 printf("%d ",*(p+5));
 return 0;
}