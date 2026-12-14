a = int(input())
numlist = list(map(int, input().split()))
k=0
for i in numlist:
    cont = 1
    if i == 1:
        continue
    elif i == 2:
        k+=1
        #print("개수{}, 소수{}".format(k, i))
        #print("***********")
        continue
    else:
        if i%2==0:
            continue
        else:
            for j in range(3, i, 2):
                if i%j==0:
                    cont += 1
    if cont==1:
        #print("개수{}, 소수{}".format(k, i))
        #print("***********")
        k+=1
print(k)