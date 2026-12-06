import java.util.*;
import java.io.*;

public class Main {
  static int[][] chessMap = {{1, -1, 1, -1, 1, -1, 1, -1},
                      {-1, 1, -1, 1, -1, 1, -1, 1},
                      {1, -1, 1, -1, 1, -1, 1, -1},
                      {-1, 1, -1, 1, -1, 1, -1, 1},
                      {1, -1, 1, -1, 1, -1, 1, -1},
                      {-1, 1, -1, 1, -1, 1, -1, 1},
                      {1, -1, 1, -1, 1, -1, 1, -1},
                      {-1, 1, -1, 1, -1, 1, -1, 1}};
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      
      int N = Integer.parseInt(st.nextToken());
      int M = Integer.parseInt(st.nextToken());

      int[][] map = new int[N][M];
      for(int r = 0; r < N; r++){
        String str = br.readLine();
        for(int c = 0; c < M; c++){
          map[r][c] = (str.charAt(c) == 'W') ? 1 : -1;
        }
      }
      int mini = 64;
      for(int r = 0; r <= N-8; r++){
        for(int c = 0; c <= M-8; c++){
          // 8x8 check
          // deque Point로 floodfill 탐색... 그러면 visited도 넣어야?
          // 중복 신경 안쓸거면 treeset써도 되나?
          // W : 1로 시작하는 경우
          int count = 0;
          for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
              if(map[r+i][c+j]!=chessMap[i][j]) count++;
            }
          }
          mini = Math.min(count, mini);
          
          // B : -1로 시작하는 경우
          count = 0;
          for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
              if(map[r+i][c+j]!=-chessMap[i][j]) count++;
            }
          }
          mini = Math.min(count, mini);
        }
      }
      System.out.println(mini);

    }
}