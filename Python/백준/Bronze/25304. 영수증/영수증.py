recipsum = int(input())
a = int(input())

for i in range(0,a):
    val, many = map(int, input().split())
    recipsum -= (int(val)*int(many))
if(recipsum == 0):
    print("Yes")
else:
    print("No")