a = int(input())
n = 0

for i in range(0, a+1):
    sum1 = sum(map(int, str(i)))
    decompose = i + sum1

    if decompose == a:
        n = i
        break
print(n)