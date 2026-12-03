import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      
      int n = Integer.parseInt(st.nextToken());
      int m = Integer.parseInt(st.nextToken());

      int[][] isWall = new int[n][m];
      for(int i = 0; i < n; i++){
        st = new StringTokenizer(br.readLine());
        for(int j = 0; j < m; j++){
          int tmp = Integer.parseInt(st.nextToken());
          if(tmp==1){
            isWall[i][j] = 1;
          }
        }
      }

      int[][] dp = new int[n][1<<m];
      for(int[] arr : dp){
        Arrays.fill(arr, -1);
      }

      int[] thisWall = new int[n];
      for(int w = 0; w < n; w++){
        for(int wc = 0; wc < m; wc++){
          thisWall[w] = (thisWall[w]<<1)+isWall[w][wc];
        }
      }

      // 첫 번째 가능한 놈들 추리기
      for(int i = 0; i < 1<<m; i++){
        if((i&i<<1)!=0) continue;
        if((i&thisWall[0])!=0) continue;

        dp[0][i] = Integer.bitCount(i);
      }

      for(int r = 1; r < n; r++){
        for(int target = 0; target < 1<<m; target++){
          if((target&(target<<1))!=0) continue;
          if((target&thisWall[r])!=0) continue;

          for(int i = 0; i < 1<<m; i++){
            if(dp[r-1][i]==-1) continue;
            if((i&target)!=0) continue;

            dp[r][target] = Math.max(dp[r][target], dp[r-1][i] + Integer.bitCount(target));
          }
        }
      }

      int maxi = 0;
      for(int i : dp[n-1]){
        maxi = Math.max(maxi, i);
      }
      System.out.println(maxi);
    }
}