#include <stdio.h>
#define MAX 400005
long long bit[MAX];
long long arr[MAX];
void update(int M, long long val, int size)
{
    while (M <= size)
    {
        bit[M] += val;
        M += M & (-M);
    }
}

long long query(int M)
{
    long long sum = 0;

    while (M > 0)
    {
        sum += bit[M];
        M -= M & (-M);
    }

    return sum;
}

int main()
{
    int N;
    scanf("%d", &N);

    int Q;
    long long x;

    for (int i = 1; i <= N; i++)
        scanf("%lld", &arr[i]);

    scanf("%d", &Q);

    int size = N + Q + 5;

    int start = Q + 1;
    for (int i = 1; i <= N; i++)
        update(start + i - 1, arr[i], size);

    int currentSize = N;

    for (int i = 0; i < Q; i++)
    {
        int type;
        scanf("%d", &type);

        if (type == 1)
        {
            int l, r;
            scanf("%d %d", &l, &r);

            int L = start + l - 1 ;
            int R = start + r - 1 ;

            long long ans = query(R) - query(L - 1);

            printf("%lld\n", ans);
        }
        else
        {
            scanf("%lld", &x);

            start--;

            update(start, x, size);
            currentSize++;

        }
    }

    return 0;
}