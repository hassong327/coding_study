basket, cont = map(int, input().split())
ballist = [0]*basket

for con in range(cont):
    i, j, k= map(int, input().split())
    for cv in range(i-1, j):
        ballist[cv] = k
    
for i in range(0, basket):
    print(ballist[i])
  
