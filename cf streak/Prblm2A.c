#include <stdio.h>
int main()
{
  int n;
  scanf("%d", &n);
  long long arr[n];
  long long prefix[n];
  for (int k = 0; k < n; k++)
  {
    scanf("%lld", &arr[k]);
  }
  prefix[0] = arr[0];
  for (int k = 1; k < n; k++)
  {
    prefix[k] = prefix[k - 1] + arr[k];
  }
  int q;
  scanf("%d", &q);
  for (int t = 0; t < q; t++)
  {
    int i, j;
    scanf("%d %d", &i, &j);
    long long ans;
    if (i == 0)
    {
      ans = prefix[j];
    }
    else
    {
      ans = prefix[j] - prefix[i - 1];
    }
    printf("%lld\n", ans);
  }
  return 0;
}