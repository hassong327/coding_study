a = []
b = []
while True:
    try:
        b.append(list(input()))
    except EOFError:
        break
max_x, max_y = 0, 0
max_x = len(b)
for i in range(0, max_x):
    max_y = max(max_y, len(b[i]))
a=[['' for _ in range (0, max_y)] for _ in range(0, max_x)]
for i in range (0, len(b)):
    for j in range(0, len(b[i])):
        a[i][j] = b[i][j]
        
for i in range(0, max_y):
    for j in range(0, max_x):
        if a[j][i]!='':
            print(a[j][i], end='')
