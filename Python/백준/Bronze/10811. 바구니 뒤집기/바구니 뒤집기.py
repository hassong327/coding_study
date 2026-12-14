basket, chance = map(int,input().split())
numlist = [0]*basket
for i in range(0, basket):
    numlist[i] = i+1
for cv1 in range(0, chance):
    i, j = map(lambda x:int(x)-1, input().split())
    a, b = i, j
    for cv2 in range(i, j+1):
        numlist[a], numlist[b] = numlist[b], numlist[a]
        a +=1
        b -=1
        if(a>b or a==b):
            break
    
for i in range(0, basket):
    print(numlist[i])