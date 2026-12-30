import java.util.*;
import java.io.*;

public class Main {
  static int N, A, B, size;
  static int answer = 0;

  static boolean[][] map;
  static int[][] newMap;
  static boolean[][] visited;
  static int[][] dp;

  static int[] dr = {-1, 0, 1, 0};
  static int[] dc = {0, 1, 0, -1};

  public static class Point {
    int r, c, step;

    public Point(int r, int c, int step){
      this.r = r;
      this.c = c;
      this.step = step;
    }
  }

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    N = Integer.parseInt(st.nextToken());
    A = Integer.parseInt(st.nextToken());
    B = Integer.parseInt(st.nextToken());

    size = 2*N-1;

    map = new boolean[N][N];
    newMap = new int[size][size];

    for(int r = 0; r < N; r++){
      String str = br.readLine();

      for(int c = 0; c < N; c++){
        map[r][c] = str.charAt(c) == ')';
      }
    }

    costingMap();

    for(int r = 0; r < size; r += 2){
      for(int c = 0; c < size; c += 2){
        dijkstra(r, c);
      }
    }

    System.out.println(answer);
  }

  public static void costingMap(){
    for(int r = 0; r < size; r++){
      for(int c = 0; c < size; c++){

        if(r%2 == 0 && c%2 == 0){
          newMap[r][c] = 0;
        }
        else if(r%2 == 1 && c%2 == 1){
          newMap[r][c] = -1;
        }
        else if(r%2 == 0){
          if(map[r/2][c/2] == map[r/2][c/2+1]){
            newMap[r][c] = A;
          }
          else{
            newMap[r][c] = B;
          }
        }
        else{
          if(map[r/2][c/2] == map[r/2+1][c/2]){
            newMap[r][c] = A;
          }
          else{
            newMap[r][c] = B;
          }
        }
      }
    }
  }

  public static void dijkstra(int startR, int startC){
    visited = new boolean[size][size];
    dp = new int[size][size];

    for(int r = 0; r < size; r++){
      Arrays.fill(dp[r], Integer.MAX_VALUE);
    }

    PriorityQueue<Point> pq = new PriorityQueue<>(
      Comparator.comparingInt(p -> p.step)
    );

    pq.offer(new Point(startR, startC, 0));
    dp[startR][startC] = 0;

    while(!pq.isEmpty()){
      Point cur = pq.poll();

      if(visited[cur.r][cur.c]){
        continue;
      }

      visited[cur.r][cur.c] = true;

      if(cur.r%2 == 0 && cur.c%2 == 0){
        answer = Math.max(answer, cur.step);
      }

      for(int i = 0; i < 4; i++){
        int nr = cur.r + dr[i];
        int nc = cur.c + dc[i];

        if(nr<0 || nr>=size || nc<0 || nc>=size){
          continue;
        }

        if(newMap[nr][nc] == -1){
          continue;
        }

        if(visited[nr][nc]){
          continue;
        }

        int nextStep = cur.step + newMap[nr][nc];

        if(dp[nr][nc] > nextStep){
          dp[nr][nc] = nextStep;
          pq.offer(new Point(nr, nc, nextStep));
        }
      }
    }
  }
}