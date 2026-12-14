inhour, inmin = map(int, input().split())
otime = int(input())

inmin += otime
while(1):
    if inmin>=60:
        inhour+=1
        inmin-=60
    else: break
while(1):
    if(inhour>=24):
        inhour-=24
    else: break

print(inhour, inmin)