word = input()
wordlist = [-1]*26

for i in range(0,len(word)):
    w2a = int(ord(word[i]))-97 #아스키로 변환 후에 wordlist에 할당할 목적
    if wordlist[w2a]!=-1: #wordlist 해당 자리에 -1이 아닌 수라면 넘어가기
        continue
    else:
        wordlist[w2a]=i #아니라면 위치 할당
        
for i in wordlist: #출력
    print(i)