#include <stdio.h>
int main() {
    int n;
    int tc = 1;

    while (scanf("%d", &n) == 1 && n >= 0) {

        int cur = 1;
        int paste = 0;

        while (cur < n) {

            if (cur * 2 <= n)
                cur = cur * 2;
            else
                cur = n;

            paste++;
        }

        printf("Case %d: %d\n", tc++, paste);
    }

    return 0;
}