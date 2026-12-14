basket, cont = map(int, input().split())
ballist = [0]*basket
for i in range(0, basket):
    ballist[i] = i+1
for cv in range(0, cont):
    i, j = map(int, input().split())
    ballist[i-1], ballist[j-1] = ballist[j-1], ballist[i-1]
for i in range(0, basket):
    print(ballist[i])