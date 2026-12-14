import sys
data= sys.stdin.read().strip().split()
a = [data[0],data[2],data[4]]
b = [data[1],data[3],data[5]]
x = 0
y = 0
for i in a:
    if a.count(i)==1:
        x = i
        break
for i in b:
    if b.count(i)==1:
        y = i
        break
    
print(x, y)