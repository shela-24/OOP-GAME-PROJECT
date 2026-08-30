#include<stdio.h>
int main(){
    long long H , O;
    while(scanf("%lld %lld", &H, &O)==2){
    if(H >= O)
        printf("%lld\n",H-O);
    else 
    printf("%lld\n", O-H);
}
    return 0;
}