numlist = []
for i in range(0, 9):
    numlist.append(int(input()))
maxn=numlist[0]
maxcount=1
for i in range(0, 9):
    if maxn < numlist[i]:
        maxn = max(maxn, numlist[i])
        maxcount = i+1
print(int(maxn))
print(int(maxcount))
