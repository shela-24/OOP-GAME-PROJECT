#include <stdio.h>

int main() {
    int n, m;
    scanf("%d %d", &n, &m);
    int check[101] = {0};
    for (int i = 0; i < n; i++) {
     int l, r;
     scanf("%d %d", &l, &r);
     for (int j = l; j <= r; j++) {
     check[j] = 1;
    }
    }
    int count = 0;
    for (int i = 1; i <= m; i++) {
    if (check[i] == 0)
    count++;
    }
    printf("%d\n", count);
    if (count > 0) {
    for (int i = 1; i <= m; i++) {
    if (check[i] == 0)
    printf("%d ", i);
 }
    printf("\n");
    }
    return 0;
}