import java.util.*;
import java.io.*;

public class Main {
  static int N, K;
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    N = Integer.parseInt(st.nextToken());
    K = Integer.parseInt(st.nextToken());
    int[] coins = new int[N];
    for(int i = 0; i < N; i++){
      coins[i] = Integer.parseInt(br.readLine());
    }

    int answer = knapsack(coins);
    System.out.println(answer);
  }
    
  public static int knapsack(int[] coins){
    int answer = 0;
    for(int i = N-1; i >= 0; i--){
      answer += K/coins[i];
      K = K % coins[i];
    }
    return answer;
  }
}