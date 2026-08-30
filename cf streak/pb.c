#include <stdio.h>
#include <string.h>

int maxLen(char s[], int n, int k, char target) {
    int left = 0;
    int change = 0;
    int ans = 0;

    for (int right = 0; right < n; right++) {
        if (s[right] != target)
            change++;

        while (change > k) {
            if (s[left] != target)
                change--;
            left++;
        }

        if (right - left + 1 > ans)
            ans = right - left + 1;
    }

    return ans;
}

int main() {
    int n, k;
    scanf("%d %d", &n, &k);

    char s[100005];
    scanf("%s", s);

    int ansA = maxLen(s, n, k, 'a');
    int ansB = maxLen(s, n, k, 'b');

    if (ansA > ansB)
        printf("%d\n", ansA);
    else
        printf("%d\n", ansB);

    return 0;
}