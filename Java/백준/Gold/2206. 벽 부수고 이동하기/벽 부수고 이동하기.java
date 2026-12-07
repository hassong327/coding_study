import java.util.*;
import java.io.*;

public class Main {
  static int N, M;
  static int answer = Integer.MAX_VALUE;

  static int[] dr = {-1, 0, 1, 0};
  static int[] dc = {0, 1, 0, -1};

  public static class Point{
    int r, c;
    int stepS;
    int stepE;
    public Point (int r, int c, int stepS, int stepE){
      this.r = r;
      this.c = c;
      this.stepS = stepS;
      this.stepE = stepE;
    }
  }

  static Point[][] visited;
  static int[][] map;
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      
      N = Integer.parseInt(st.nextToken());
      M = Integer.parseInt(st.nextToken());
      visited = new Point[N][M];
      for(int i = 0; i < N; i++){
        for(int j = 0; j < M; j++){
          visited[i][j] = new Point(i, j, -1, -1);
        }
      }
      map = new int[N][M];
      for(int i = 0; i < N; i++){
        String str = br.readLine();
        for(int j = 0; j < M; j++){
          map[i][j] = str.charAt(j)-'0';
        }
      }

      findingPath(new Point(0, 0, 1, -1), new Point(N-1, M-1, -1, 1));
      System.out.println(answer==Integer.MAX_VALUE?-1:answer);
    }

    public static void findingPath(Point S, Point E){
      if(S.r==E.r && S.c==E.c){
        answer = 1;
        return;
      }
      ArrayDeque<Point> dq = new ArrayDeque<>();
      dq.offerLast(S);
      dq.offerLast(E);
      
      visited[S.r][S.c].stepS = 1;
      visited[E.r][E.c].stepE = 1;
      

      while(!dq.isEmpty()){
        Point cur = dq.pollFirst();
        int curR = cur.r;
        int curC = cur.c;

        for(int i = 0; i < 4; i++){
          int nextR = curR + dr[i];
          int nextC = curC + dc[i];

          if(nextR >= 0 && nextR < N && nextC >= 0 && nextC < M){
            // S에서 시작
            if(cur.stepS!=-1){
              if(map[nextR][nextC]==1){
                for(int j = 0; j < 4; j++){
                  if((nextR+dr[j] >= 0 && nextR+dr[j]<N && nextC+dc[j] >=0 && nextC+dc[j] < M) && (visited[nextR+dr[j]][nextC+dc[j]].stepE!=-1)){
                    answer = Math.min(answer, visited[nextR+dr[j]][nextC+dc[j]].stepE + cur.stepS + 1);
                  }
                }
                continue;
              }
              if(visited[nextR][nextC].stepE!=-1) answer = Math.min(answer, visited[nextR][nextC].stepE + cur.stepS);
              // 이미 한 번 도착했더라면 무시
              if(visited[nextR][nextC].stepS!=-1) continue;
              dq.offerLast(new Point(nextR, nextC, cur.stepS+1, cur.stepE));
              visited[nextR][nextC].stepS = cur.stepS+1;
            }

            // E에서 시작
            else{
              if(map[nextR][nextC]==1){
                for(int j = 0; j < 4; j++){
                  if((nextR+dr[j] >= 0 && nextR+dr[j]<N && nextC+dc[j] >=0 && nextC+dc[j] < M) && (visited[nextR+dr[j]][nextC+dc[j]].stepS!=-1)){
                    answer = Math.min(answer, visited[nextR+dr[j]][nextC+dc[j]].stepS + cur.stepE + 1);
                  }
                }
                continue;
              }
              if(visited[nextR][nextC].stepS!=-1) answer = Math.min(answer, visited[nextR][nextC].stepS + cur.stepE);
              // 이미 한 번 도착했더라면 무시
              if(visited[nextR][nextC].stepE!=-1) continue;
              dq.offerLast(new Point(nextR, nextC, cur.stepS, cur.stepE+1));
              visited[nextR][nextC].stepE = cur.stepE+1;
            }

          }
        }
      }
    }
}