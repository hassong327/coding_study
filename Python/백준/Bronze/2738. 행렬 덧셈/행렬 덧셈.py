x, y = map(int, input().split())
a, b = [],[]
#for i in range(0, x):
#    line = [] #line 리스트로 받을경우
#    for j in range(0,y):
#        line.append(int(input()))
#    a.append(line)
 
for i in range(x):
    a.append(list(map(int, input().split())))
    
for i in range(0, x):
    b.append(list(map(int, input().split()))) #바로 list로 만들고 받기

c=[]
for i in range(0,x):
    line = []
    for j in range(0,y):
        line.append((a[i][j]+b[i][j]))
    c.append(line)

for i in range(0,x):
    for j in range(0,y):
        print(c[i][j])