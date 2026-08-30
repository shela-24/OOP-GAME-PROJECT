#include <stdio.h>
#include <stdlib.h>

#define MAXSIZE 200005 

long long bit[MAXSIZE];
int M;

void update(int i, long long val) {
    for (; i <= M; i += i & (-i))
        bit[i] += val;
}

long long query(int i) { 
    long long s = 0;
    for (; i > 0; i -= i & (-i))
        s += bit[i];
    return s;
}

long long rangeQuery(int l, int r) {
    if (l > r) return 0;
    return query(r) - query(l - 1);
}

static inline int readInt() {
    int c = getchar_unlocked();
    int sign = 1;
    while (c != '-' && (c < '0' || c > '9')) c = getchar_unlocked();
    if (c == '-') { sign = -1; c = getchar_unlocked(); }
    int x = 0;
    while (c >= '0' && c <= '9') {
        x = x * 10 + (c - '0');
        c = getchar_unlocked();
    }
    return x * sign;
}

int main() {
    int N = readInt();

    int Q;
    
    long long *initArr = (long long*) malloc(sizeof(long long) * (N + 1));
    for (int i = 1; i <= N; i++)
        initArr[i] = readInt();

    Q = readInt();

    M = N + Q;
    for (int i = 0; i <= M; i++) bit[i] = 0;

    int front = M - N + 1;

    for (int i = 1; i <= N; i++) {
        update(front + i - 1, initArr[i]);
    }
    free(initArr);

    for (int q = 0; q < Q; q++) {
        int type = readInt();
        if (type == 1) {
            int l = readInt();
            int r = readInt();
            long long pl = front + l - 1;
            long long pr = front + r - 1;
            printf("%lld\n", rangeQuery((int)pl, (int)pr));
        } else {
            int x = readInt();
            front--;
            update(front, x);
        }
    }

    return 0;
}