a = int(input())
b = list(map(int, input().split()))
minnum, maxnum = b[0], b[0]
for i in range(a):
    minnum = min(minnum, b[i])
    maxnum = max(maxnum, b[i])
print("{} {}".format(minnum, maxnum))