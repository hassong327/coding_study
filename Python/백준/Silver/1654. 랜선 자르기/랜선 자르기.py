import sys
import math

n, b = map(int, input().split())

arr = [int(input()) for _ in range(n)]


lt = 1
rt = max(arr)

mid = (rt+lt)//2
res = 0

while lt<=rt:
    for i in arr:
        res+=(i//mid)
    if res>=b:
        lt = mid+1
    else:
        rt = mid -1
    res = 0
    mid = (lt+rt)//2
print(mid)