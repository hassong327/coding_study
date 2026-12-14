cont = int(input())
for i in range(0, cont):
    a, wordlist = input().split()
    prword = []
    k = 0
    for j in range(0, len(wordlist)):
        prword.append(wordlist[k]*int(a))
        k+=1
    print(''.join(map(str, prword)))