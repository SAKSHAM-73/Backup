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
    #include <stdio.h>
//  char st1[40];
 char st2[40];
//  char* ptr=st1;
//  printf("Enter Value of first string\n");
//  scanf("%s",st1);
//  printf("%s",ptr);
char c;
int i=0;\
// scanf("%c",&c);
while(c!='\n'){
    // printf("run:");
    scanf("%c",&c);
    st2[i]=c;
    fflush(stdin);
    i++;
}
st2[i]='\0';
printf("the value of str2 %s",st2);
} 



