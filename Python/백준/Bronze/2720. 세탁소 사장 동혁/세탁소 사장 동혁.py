a = int(input())
gusrum = [[0 for _ in range(4)] for _ in range(a)] 
#쿼터 0.25, 다임 0.10, 니켈 0.05, 페니 0.01
b=[]
for i in range(0, a):
    b.append(int(input()))
cont = 0
for i in b:
    k = i
    while (k!=0):
        if k-25 >=0:
            k-=25
            gusrum[cont][0]+=1
        elif k-10 >=0:
            k-=10
            gusrum[cont][1]+=1
        elif k-5 >=0:
            k-=5
            gusrum[cont][2]+=1
        else:
            k-=1
            gusrum[cont][3]+=1
    cont+=1
    if cont >= a:
        break
for i in range(0, a):
    print(*gusrum[i])