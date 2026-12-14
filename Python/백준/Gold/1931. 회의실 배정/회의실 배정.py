import sys

n = int(input())

arr = []

for i in range(n):
    start, end = map(int, input().split())
    arr.append((start, end))
# 튜플의 경우, 앞의 자료값에 대해 먼저 정렬하고, 같다면 뒤의 자료값을 이용함
# 람다에서 x는 매개변수
# 여기서는 x[1]이 end가 되고, x[0]은 start
arr.sort(key = lambda x: (x[1], x[0]))

end_time = 0
cnt = 0
for s, e in arr:
    if s >= end_time:
        end_time = e
        cnt += 1
print(cnt)