conv, a = map(int, input().split())
numlist = list(map(int,input().split()))

for i in range(conv):
    if(numlist[i]<a):
        print(numlist[i])