import sys
import math

n = int(input())

arr = list(map(int, input().split()))
arr.sort()

a = int(input())
tmp = map(int, input().split())

for i in tmp:
    lt = 0
    rt = n-1
    mid = (rt+lt)//2
    ans = 0
    while lt<=rt:
        if i > arr[mid]:
            lt = mid+1
            mid = (rt+lt)//2
        elif i == arr[mid]:
            ans = 1
            break
        else:
            rt = mid - 1
            mid = (rt+lt)//2
    if ans==1:
        print(1)
    else:
        print(0)
        