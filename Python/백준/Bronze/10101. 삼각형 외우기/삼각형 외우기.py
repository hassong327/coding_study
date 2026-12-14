import sys
def isSquare():
    numlist = list(map(int,sys.stdin.read().strip().split()))
    if sum([num for num in numlist])==180:
        if numlist[0]==numlist[1] or numlist[1]==numlist[2] or numlist[0]==numlist[2]:
            if numlist[0]==numlist[1] and numlist[1]==numlist[2]:
                print("Equilateral")
                return
            print("Isosceles")
            return
        print("Scalene")
        return
        
    else:
        print("Error")
        return

isSquare()