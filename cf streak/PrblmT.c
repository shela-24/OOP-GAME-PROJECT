#include <stdio.h>

int main() {
    int n, k;
    scanf("%d %d", &n, &k);

    int seen[101] = {0};
    int ans[100];
    int count = 0;

    for (int i = 0; i < n; i++) {
        int rating;
        scanf("%d", &rating);

        if (seen[rating] == 0) {
            seen[rating] = 1;
            ans[count] = i + 1;
            count++;
        }
    }

    if (count >= k) {
        printf("YES\n");

        for (int i = 0; i < k; i++) {
            printf("%d ", ans[i]);
        }
    } else {
        printf("NO\n");
    }

    return 0;
}