#include <stdio.h>
int main() {
    int a, b;
   while(scanf("%d %d", &a, &b)==2){
    int sockets = 1;
    int strips = 0;
    while (sockets <b) {
        sockets += (a - 1);
        strips++;
    }
    printf("%d\n", strips);
}
    return 0;
}