import sys

n, m = map(int, input().split())
arr = []
for _ in range(0, n):
    arr.append(int(input()))
    
arr.sort()
lt = 0
rt = arr[0]*m
mid = 0
while lt<=rt:
    mid = (lt+rt)//2
    tmp = 0
    for i in arr:
        tmp += mid//i
        if tmp >= m:
            break
    if tmp >= m:
        ans = mid
        rt = mid - 1
    else:
        lt = mid + 1
print(ans)