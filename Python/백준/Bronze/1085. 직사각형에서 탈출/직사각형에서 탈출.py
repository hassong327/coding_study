def shot_dis(a):
    min_dis = min(a[0], a[1], a[2]-a[0], a[3]-a[1])
    return min_dis

numlist = list(map(int, input().split()))
print(shot_dis(numlist))