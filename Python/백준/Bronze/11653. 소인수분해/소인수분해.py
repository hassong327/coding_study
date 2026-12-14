import sys

def soinsu(a):
    if a == 1:
        return
    cnt = 2
    while cnt * cnt <= a:
        while a % cnt == 0:
            print(cnt)
            a //= cnt  # 정수 나눗셈으로 변경
        cnt += 1
    if a > 1:  # 남은 값이 1보다 크면 마지막 소수 출력
        print(a)

num = int(sys.stdin.readline().strip())
soinsu(num)  # 올바른 변수명 사용
