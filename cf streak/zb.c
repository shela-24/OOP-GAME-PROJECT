#include <stdio.h>
#include <stdbool.h>

#define MAX 300005

char s[MAX];
long long a[MAX];

bool check(int n, int k, long long x) {
    int seg = 0;
    bool inGroup = false;

    for (int i = 0; i < n; i++) {
        if (a[i] > x && s[i] == 'R') {
            inGroup = false;
        } else if (a[i] > x && s[i] == 'B') {
            if (!inGroup) {
                seg++;
                inGroup = true;
            }
        }
    }

    return seg <= k;
}

int main() {
    int T;
    scanf("%d", &T);

    while (T--) {
        int n, k;
        scanf("%d %d", &n, &k);

        scanf("%s", s);

        long long mx = 0;
        for (int i = 0; i < n; i++) {
            scanf("%lld", &a[i]);
            if (a[i] > mx) mx = a[i];
        }

        long long lo = -1, hi = mx;

        while (hi - lo > 1) {
            long long mid = (lo + hi) / 2;
            if (check(n, k, mid))
                hi = mid;
            else
                lo = mid;
        }

        printf("%lld\n", hi);
    }

    return 0;
}