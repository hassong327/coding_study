a, b = map(int, input().split())
c = 1
k = 0
while True:
    if a%c==0:
        k+=1
        if k== b:
            break
    if a < c:
        c=0
        break
    c+=1
print(c)