square_num = int(input())
a = []

# 입력받기
for _ in range(square_num):
    x, y = map(int, input().split())
    a.append([x, y, x + 10, y + 10])  # x, y, xmax, ymax 저장

# 전체를 포함하는 최소 사각형 구하기
xmin = min(a[i][0] for i in range(square_num))
ymin = min(a[i][1] for i in range(square_num))
xmax = max(a[i][2] for i in range(square_num))
ymax = max(a[i][3] for i in range(square_num))

# 전체 종이의 크기만큼 배열 생성
width = xmax - xmin
height = ymax - ymin
totsquare = [[0] * height for _ in range(width)]

# 사각형을 totsquare에 채우기
for i in range(square_num):
    for x in range(a[i][0] - xmin, a[i][2] - xmin):
        for y in range(a[i][1] - ymin, a[i][3] - ymin):
            totsquare[x][y] = 1  # 해당 부분을 1로 설정

# 전체 1의 개수 세기
total_area = sum(sum(row) for row in totsquare)
print(total_area)
