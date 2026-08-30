#include <stdio.h>
#include <string.h>

int main() {
    char s[20];
    int x = 1;

    while (scanf("%s", &s) == 1) {

        if (strcmp(s, "*") == 0)
            break;

        if (strcmp(s, "Hajj") == 0)
            printf("Case %d: Hajj-e-Akbar\n", x);
        if(strcmp(s,"Umrah") == 0)
            printf("Case %d: Hajj-e-Asghar\n", x);

        x++;
    }

    return 0;
}