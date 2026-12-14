import sys
a = []
#while True:
#    line=[]
#    subline = []
#    try:
#        inputinteger = int(input())
#        if inputinteger == "":
#            line.append(subline)
#            break
#        subline.append(inputinteger)
#    except EOFError:
#        subline.append(inputinteger)
#        break
data = list(map(int, sys.stdin.read().split()))
a=[data[i*9:(i+1)*9]for i in range(0, 9)]
maxval = 0
maxmat = [0,0]
for i in range(0, 9):
    for j in range(0, 9):
        if(max(maxval, a[i][j])==a[i][j]):
            maxval = a[i][j]
            maxmat = [i, j]
print(maxval)
for i in maxmat:
    print(i+1)