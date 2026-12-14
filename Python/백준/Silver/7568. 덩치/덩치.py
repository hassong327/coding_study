n = int(input())
arr = []
for _ in range(n):
    w, h = map(int, input().split())
    arr.append((w, h))
cnt = 1
res = []
for w, h in arr:
    for w_c, h_c in arr:
        if w<w_c and h<h_c:
            cnt+=1
    print(cnt)
    cnt = 1