def adj_blackjack():
    a, b = map(int, input().split())
    numlist = list(map(int,input().split()))
    near_num = numlist[0]
    for i in range(0, a):
        for j in range(i+1, a):
            for k in range(j+1, a):
                if (numlist[i]+numlist[j]+numlist[k])==b:
                    return b
                elif (numlist[i]+numlist[j]+numlist[k])<b:
                    near_num = max(near_num, (numlist[i]+numlist[j]+numlist[k]))
    return near_num

print(adj_blackjack())