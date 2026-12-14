a = int(input())
b = int(input())
tot = a*b

for i in range(0, 3):
    print(int(a)*(int(b)%10))
    b = b/10
print(tot)