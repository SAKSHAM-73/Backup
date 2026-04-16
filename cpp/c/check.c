#include<stdio.h>
int main()
{
    char a[100];                                                                     
    char b[100];                                                                     
    int i=0;     
    printf("Enter first array:");                                                            
    scanf("%s",a);                                                                     
    fflush(stdin);                                                               
    char c;                                                                 
    printf("Enter second array:");                                                                 
    while(c!='\n')                                                                     
    {      
      // fflush(stdin);                                                                                                                                
      scanf("%c",&c);                                                                     
      b[i]=c;                                                                 
      i++;                                                                     
    }                                                                     
    b[i]='\0';
    printf("The first array:%s\n",a);                                                                     
    printf("The second array:%s",b);     
    return 0;                                                                

}