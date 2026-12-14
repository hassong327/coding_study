a = int(input())
b = 1
c = 0
k = 1
if a ==1:
    print('1/1')
else:
    while True:
        if(a>b):
            c=b
            b+=k+1
            k+=1
        else:
            cont = a-c
            if k%2==1:
                print("{}/{}".format(k-(cont-1),cont))
            else:
                print("{}/{}".format(cont,k-(cont-1)))
            break