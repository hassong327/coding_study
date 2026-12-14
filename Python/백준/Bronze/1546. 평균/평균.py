conv = int(input())
score_list = list(map(float, input().split()))
max_score = score_list[0]
for i in score_list:
    max_score = max(max_score, i)

for i in range(0, conv):
    score_list[i] = (score_list[i]/max_score)*100
totsum = 0
for i in score_list:
    totsum += i
print("{:.2f}".format(totsum/conv))