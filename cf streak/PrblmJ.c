#include <stdio.h>
int main()
{
    int T;
    scanf("%d", &T);
    while (T--)
    {
        int X, Y;
        scanf("%d %d", &X, &Y);
        int tt1 = (500 - X * 2) + (1000 - (X + Y) * 4);
        int tt2 = (1000 - Y * 4) + (500 - (X + Y) * 2);
        if (tt1 > tt2)
            printf("%d\n", tt1);
        else
            printf("%d\n", tt2);
    }
    return 0;
}