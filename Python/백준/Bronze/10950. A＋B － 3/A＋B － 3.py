T = int(input())
list1=[]
for i in range(0, T):
  a, b = map(int, input().split())
  list1.append(int(a+b))
for i in range(0,T):
  print(list1[i])