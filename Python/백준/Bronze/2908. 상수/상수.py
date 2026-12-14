a = list(map(int,input().split()))
for i in range(0, len(a)):
    a[i] = int(str(a[i])[::-1])
print(max(a))