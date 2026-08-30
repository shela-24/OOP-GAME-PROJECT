#include <stdio.h>

int main()
{
    int N, Q;

    scanf("%d %d", &N, &Q);

    long long a[N];

    for (int i = 0; i < N; i++)
    {
        scanf("%lld", &a[i]);
    }

    while (Q--)
    {
        long long x;
        scanf("%lld", &x);

        int left = 0;
        int right = N - 1;
        int answer = -1;

        while (left <= right)
        {
            int mid = left + (right - left) / 2;

            if (a[mid] == x)
            {
                answer = mid;
                right = mid - 1;
            }
            else if (a[mid] < x)
            {
                left = mid + 1;
            }
            else
            {
                right = mid - 1;
            }
        }

        printf("%d\n", answer);
    }

    return 0;
}