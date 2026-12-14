a = int(input()) # n번째
temp = 666 # init number

cnt = 0 # if cnt == a -> 완료
check = '666' # 우리가 확인할 숫자 6이 연속 3개 이상

while True:
    if check in str(temp):
        cnt += 1
    if cnt == a:
        break
    temp += 1

print(temp)