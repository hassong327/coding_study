a = int(input())
numlist = []
for i in range(0, a):
    numlist.append(list(map(int, input().split())))

min_x = numlist[0][0]
max_x = numlist[0][0]
min_y = numlist[0][1]
max_y = numlist[0][1]

for i in range(0, len(numlist)):
    min_y = min(min_y, numlist[i][1])
    max_y = max(max_y, numlist[i][1])
    min_x = min(min_x, numlist[i][0])
    max_x = max(max_x, numlist[i][0])

print((max_x-min_x)*(max_y-min_y))