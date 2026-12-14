import java.util.*;
import java.io.*;

public class Main {
  static int N, M;
  static int[][] dp;
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int testNum = Integer.parseInt(br.readLine());
      for(int tc = 0; tc < testNum; tc++){
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        
        boolean[][] map = new boolean[N][M];
        for(int r = 0; r < N; r++){
          String str = br.readLine();
          for(int c = 0; c < M; c++){
            char ch = str.charAt(c);
            if(ch=='.'){
              map[r][c] = true;
            }
          }
        }
        dp = new int[N][1<<M];
        for(int i = 0; i < N; i++){
          Arrays.fill(dp[i], -1);
        }
        int answer = dfs(map, 0, 0);
        System.out.println(answer);
      }
    }

    public static int dfs(boolean[][] map, int row, int post){
      
      // 끝에 와버렸다...
      if(row == map.length){
          return 0;
      }
      // 이미 왔다...
      if(dp[row][post]!=-1){
        return dp[row][post];
      }

      int answer = 0;
      int nope = 0;

      for(int c = 0; c < M; c++){
        if(map[row][c]!=true){
          nope = nope | (1 << c);
        }
      }

      for(int current = 0; current < (1 << M); current++){
        if((current & nope) != 0) continue;
        if((current & (current << 1)) != 0) continue;
        if((current & (post << 1)) != 0) continue;
        if((current & (post >> 1)) != 0) continue;

        int tmp = Integer.bitCount(current) + dfs(map, row + 1, current);
        answer = Math.max(answer, tmp);
      }
      return dp[row][post] = answer;
  }
}