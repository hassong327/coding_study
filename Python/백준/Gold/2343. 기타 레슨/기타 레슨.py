import sys

n, b = map(int, input().split())

arr = list(map(int, input().split()))

lt = max(arr)
rt = sum(arr)

mid = (rt+lt)//2

while lt <= rt:
    res = 0
    state = 1
    for i in arr:
        if (res + i)>mid:
            state +=1
            res = i
        else:
            res+=i
            
    if state>b:
        
        lt = mid+1
    else:
        rt = mid -1
    mid = (lt+rt)//2
    state = 0
print(lt)