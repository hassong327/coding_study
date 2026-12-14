inhour, inmin = map(int, input().split())

if(inhour==0):
    if (inmin-45<0):
        inhour = 23
        inmin+=15
        print(inhour,inmin)
    else:
        inmin -=45
        print(inhour,inmin)
else:
    if (inmin-45<0):
        inhour-=1
        inmin+=15
        print(inhour,inmin)
    else:
        inmin -=45
        print(inhour,inmin)