#include <stdio.h>
#include<string.h>
int main(){
    int T;
    scanf("%d",&T);
    while(T--){
        int N;
        scanf("%d",&N);
        int START38=0 , LTIME108=0;
        char contest[20];
        for(int i=0;i<N;i++) {
            scanf("%s",contest);
            if(strcmp(contest,"START38")==0)
            START38++;
            else
            LTIME108++;
        }
        printf("%d %d\n",START38,LTIME108);
        }
        return 0;
    }
