import sys
input = sys.stdin.readline

n = int(input())
arr = []
if n == 0:
    print(0)
else:
    for _ in range(n):
        arr.append(int(input()))
    arr.sort()
    m = int(n*0.15 + 0.5)
    arr = arr[m:n-m]
    ans = int(sum(arr)/len(arr)+0.5)
    print(ans)