#include<stdio.h>
#include<stdlib.h>
int compare(const void *a, const void *b){
    return (*(int *)a - *(int *)b);
}
int main(){
    int N;
    scanf("%d", &N);
    int d[N];
    for (int i = 0; i < N; i++){
        scanf("%d", &d[i]);
    }
    qsort(d,N,sizeof(int),compare);
    printf("%d\n", d[N/2]-d[N/2 -1]);
    return 0;
}
