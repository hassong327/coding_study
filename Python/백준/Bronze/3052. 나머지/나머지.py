numlist = [0]*10
for i in range(0,10):
    numlist[i]=int(input())%42
unique_set = set(numlist)
print(len(unique_set))