a, b, c = map(int, input().split())

#if c-a <= 0: #하루에 올라갈 경우(올라가는 거리>=총거리)
#    print(1)
#else:
#    oneday_up = a-b
#    if (c-a)%oneday_up==0:#딱 도착하는 경우 
#        print(int((c-a)/oneday_up +1))
#    else: #추가로 하루가 더 필요함
#        print(int(c/oneday_up)+1)
# 첫날 정상 도착할 경우
if c <= a:
    print(1)
else:
    oneday_up = a - b 
    if (c - a) % oneday_up == 0:
        print((c - a) // oneday_up + 1)
    else:
        print((c - a) // oneday_up + 2)