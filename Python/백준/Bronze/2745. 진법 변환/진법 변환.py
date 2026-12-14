a = list(input().split())
num = list(a[0].lower())
bnum = int(a[1])
tot = 0
k=0
for i in num[::-1]:
    if i.isdigit()==True:
        tot += int(i)*(bnum**k)
    else:
        tot += (ord(i)-87)*(bnum**k)
    k+=1
print(tot)