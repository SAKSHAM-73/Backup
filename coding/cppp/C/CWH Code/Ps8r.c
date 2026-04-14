#include <stdio.h>
#include<string.h>
// int length(char arr[])
// {
//     int i=0;
//     while(arr[i]!='\0')
//     {
//         i++;
//     }
//     return i;
// }
char* slice(char a[],int z,int b)
{
    char res[100];char *ptr=res;
    for(int i=z;i<=b;i++)
    {
        *ptr=a[i];
        ptr++;
    }
    *ptr='\0';

    return res;
}
void main(){
    // char slice(char a[],)
    char name[]="SAKSHAM";
    // printf("%d ",length(name));
    // printf("%d",strlen(name)); 
    printf("%s",slice(name,2,5));
}