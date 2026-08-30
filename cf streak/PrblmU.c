#include<stdio.h>
int main(){
    int t,a,b,i,sum;
    scanf("%d",&t);
    for(int tc = 1; tc<=t;tc++){
        scanf("%d %d", &a,&b);
        sum = 0;
        for(i=a;i<=b;i++)
        {
          if(i%2 != 0){
            sum+=i;
          }
        }
        printf("Case %d: %d\n",tc,sum);
    }
    return 0;
}