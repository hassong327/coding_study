start_num = int(input())
end_num = int(input())
tot = 0
first_prime = 0
#################################################
for i in range(start_num, end_num+1):
    is_prime = 0
    if i == 1:
        continue
    elif i == 2:
        first_prime = 2
    else:
        if i%2==0:
            continue
        for j in range(3, i, 2):
            if i%j==0:
                is_prime+=1
    if is_prime == 0:
        tot += i
        if first_prime == 0:
            first_prime = i
##################################################
if tot ==0:
    print(-1)
else:
    print(tot)
    print(first_prime)