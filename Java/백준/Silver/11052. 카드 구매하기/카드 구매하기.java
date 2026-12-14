import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[] cardPack;
    // 원소로 갖는 값은 지불해야 하는 cost
    static int[] dp;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        cardPack = new int[N+1];
        dp = new int[N+1];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 1; i <= N; i++){
            cardPack[i] = Integer.parseInt(st.nextToken());
        }

        duplicatableNapsack();
        System.out.println(dp[N]);
    }

    // 중복 가능한 napsack 문제
    public static void duplicatableNapsack(){
        for(int i = 1; i < N+1; i++){
            int cost = cardPack[i];
            for(int j = 1; j < N+1; j++){
                if(j>=i){
                    dp[j] = Math.max(dp[j], dp[j-i]+cost);
                }
            }
        }
    }
}