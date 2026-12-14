while True:
    num = int(input())
    if num == -1:
        break
    else:
        cont = 0
        numlist = []
        while cont < num-1:
            cont+=1
            if num%cont==0:
                numlist.append(cont)
        if sum(numlist)==num:
            print(f"{num} = " + " + ".join(map(str,numlist)))
        else:
            print("{} is NOT perfect.".format(num))