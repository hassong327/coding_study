import sys
def big_o():
    numlist = list(map(int,sys.stdin.read().strip().split()))
    if numlist[0]==numlist[2]: #f와 g의 기울기가 같다면
        if numlist[1]>0:
            return(0)
        else:
            return(1)
    if numlist[0]>numlist[2]: #f가 g보다 기울기가 클 때 -> X
        return 0
    else:
        if (numlist[0]*numlist[3]+numlist[1] <= numlist[2]*numlist[3]):
            #f가 g보다 기울기가 작을 때 -> 초기값 대입 시 성립해야함
            return 1
        else:
            return 0

print(big_o())