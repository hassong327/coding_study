import sys

n, c = map(int, input().split())
arr = []
for _ in range(0, n):
    arr.append(int(input()))

arr.sort()
lt = 1
rt = arr[-1]
mid = 0
tmp = 0
while lt<=rt:
    tmp = arr[0]
    cnt = 1
    for i in arr:
        if i-tmp>=mid:
            tmp = i
            cnt += 1
        else:
            tmp = tmp
            continue
    if cnt >= c:
        lt = mid + 1
    else:
        rt = mid - 1
    mid = (lt+rt)//2
print(mid)