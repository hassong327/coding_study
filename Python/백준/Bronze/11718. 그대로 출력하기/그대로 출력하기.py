a = []
while True:
    try:
        line = input()
        a.append(line)
    except EOFError:
        break
for i in a:
    print(i)
    