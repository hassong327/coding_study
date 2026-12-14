dialist=["abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"]
a = input().lower()
b = []
for i in a:
    k=0
    for j in dialist:
        if i in j:
            break
        else: k+=1
    b.append(k+3)
print(sum(b))