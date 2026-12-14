n, m = map(int, input().split())
num = int(input())
num = list(map(int, str(num)))

stack = []
for x in num:
    while m>0 and stack and stack[-1]<x:
        m-=1
        stack.pop()
    stack.append(x)
if m!=0:
    stack = stack[:-m]
print(''.join(map(str, stack)))