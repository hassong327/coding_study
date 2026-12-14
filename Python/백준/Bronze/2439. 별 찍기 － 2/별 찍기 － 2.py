cont = int(input())

for i in range(1, cont+1):
    stars = " "*(cont-i)+"*" * i
    print("{}".format(stars))