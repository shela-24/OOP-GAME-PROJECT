#include <stdio.h>
int main (){
    int t;
    scanf("%d",&t);
    while(t--){
        int n;
        scanf("%d",&n);
        long long sum =0;
        for(int i=0; i<n;i++){
            int x;
            scanf("%d",&x);
            sum += x;
    }
    long long m = sum % 4;
    if(m<0)
    m += 4;
    printf(m == 0 ? "YES\n" : "NO\n");
}
    return 0;
}