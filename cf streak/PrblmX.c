#include<stdio.h>
int main(){
    int X;
    scanf("%d",&X);
    int A,B;
    scanf("%d %d",&A,&B);
    if(A+B<=X)
        printf("yes\n");
    else
        printf("no\n");
}