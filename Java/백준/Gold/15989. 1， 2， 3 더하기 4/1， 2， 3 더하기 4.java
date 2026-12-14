import java.util.*;
import java.io.*;

class Main {

    static int[] dp;
    static int N;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase = Integer.parseInt(br.readLine());
        dp = new int[10001];
        
        for(int i = 0; i < testCase; i++){
            N = Integer.parseInt(br.readLine());
            int answer = dfs(N);
            System.out.println(answer);
        }
    }

    public static int dfs(int cnt){
        // 이 3개는 static하게 내보낼 수 있음
        if(cnt < 3){
            if(cnt == 1) return 1;
            else if(cnt==2) return 2;
            else return 1;
        }

        // 이미 계산되었다면 -> return 해주기
        if(dp[cnt]!=0){
            return dp[cnt];
        }

        // 음... 3 쓰는 경우랑 안쓰는경우?
        // 3은... return 2임...
        // 일단 여기까지는 3이상이니까...
        // 그러네 3에서 그냥 3이 있으니까 2가 아니라 3이네
        dp[cnt] = (cnt/2+1) + dfs(cnt-3);

        return dp[cnt];
    }
}