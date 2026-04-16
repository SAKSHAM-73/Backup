#include <stdio.h>
#include<stdlib.h>
int main()
{
   int *ptr;
   int *ptr2;
//    ptr=(int *)malloc(6*sizeof(int));
   for (int i=0;i<6;i++)
   {
     ptr=(int *)malloc(6*sizeof(int));
    scanf("%d",&ptr[i]);free(ptr);
   }
//    free(ptr);
   ptr2=(int *)calloc(6,sizeof(int));
   free(ptr2);
   int *ptr3;
   ptr3=(int *)malloc(5*sizeof(int));
   ptr3=realloc(ptr,10*sizeof(int));
   free(ptr3);
   return 0;
}