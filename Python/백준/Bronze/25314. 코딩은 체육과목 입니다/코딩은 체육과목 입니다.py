a = int(input())
countnum = 0

while(1):
    if(a<4):
        break
    else:
        countnum+=1
        a-=4
for i in range(0, countnum):
    print("long")
print("int")