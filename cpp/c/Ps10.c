#include <stdio.h>
void main(){
    FILE *ptr;
    ptr=fopen("Question1.txt","r");
    int i=0;
    int temp;
    fscanf(ptr,"%d",&temp);
    while(i<3)
    {
      printf("%d ",temp);
      fscanf(ptr,"%d",&temp);i++;
    //   temp=fgetc(ptr);
    //   printf(" ");
    }
    fclose(ptr);
}