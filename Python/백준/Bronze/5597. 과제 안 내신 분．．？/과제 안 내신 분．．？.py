list1 = [0 for i in range(30)]
for i in range(0, 28):
  a=int(input())
  list1[int(a-1)] = 1 
for i in range(0,30):
  if list1[i] != 1:
    print(i+1)