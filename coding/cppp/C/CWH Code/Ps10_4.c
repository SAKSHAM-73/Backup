#include <stdio.h>
void main(){
    int a,b;
    char n[50],m[50];
    printf("Enter name and salary:");
    scanf("%s %d",n,&a);
    printf("Enter name and salary:");
    scanf("%s %d",m,&b);
    FILE *ptr;
    ptr=fopen("Q4.txt","w");
    fprintf(ptr,"%s:$%d\n",n,a);
    fprintf(ptr,"%s:$%d\n",m,b);
    fclose(ptr);
}