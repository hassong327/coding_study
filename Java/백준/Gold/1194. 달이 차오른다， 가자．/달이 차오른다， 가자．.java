import java.util.*;
import java.io.*;

public class Main {
  static char[][] map;

  static int N, M;

  static int[] dr = {-1, 0, 1, 0};
  static int[] dc = {0, 1, 0, -1};

  public static class Point{
    int r, c;
    int[] keys = new int[1<<6];
    public Point(int r, int c, int[] keys){
      this.r = r;
      this.c = c;
      this.keys = keys;
    }
  }

  static Point[][] visited;

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      N = Integer.parseInt(st.nextToken());
      M = Integer.parseInt(st.nextToken());
      map = new char[N][M];
      int startR = 0;
      int startC = 0;
      for(int i = 0; i < N; i++){
        String str = br.readLine();
        for(int j = 0; j < M; j++){
          map[i][j] = str.charAt(j);
          if(map[i][j]=='0'){
            startR = i;
            startC = j;
          }
        }
      }

      visited = new Point[N][M];
      int[] tmpKeys = new int[1<<6];
      Arrays.fill(tmpKeys, -1);
      for(int i = 0; i < N; i++){
        for(int j = 0; j < M; j++){
          visited[i][j] = new Point(i, j, tmpKeys.clone());
        }
      }

      int answer = bfs(startR, startC);
      System.out.println(answer);



    }

    public static int bfs(int startR, int startC){
      ArrayDeque<Point> dq = new ArrayDeque<>();
      int[] tmpKeys = new int[1<<6];
      Arrays.fill(tmpKeys, -1);
      tmpKeys[0] = 0;
      dq.offerLast(new Point(startR, startC, tmpKeys));

      while(!dq.isEmpty()){
        Point cur = dq.pollFirst();

        int curR = cur.r;
        int curC = cur.c;
        //System.out.println(curR + " " + curC);
        int[] curKeys = cur.keys;

        if(map[curR][curC]=='1'){
          for(int k = 0; k < (1<<6); k++){
            if(curKeys[k]!=-1) return curKeys[k];
          }
        }

        // visited의 지금 좌표에서 keys에 어떤 값이 있다면? 이미 최소일것. bfs니까.
        for(int i = 0; i < (1<<6); i++){
          if(visited[curR][curC].keys[i]!=-1){
            continue;
          }
          // 그게 아니라면 바로 추가.
          else if(curKeys[i]!=-1){
            visited[curR][curC].keys[i] = curKeys[i];
          }
        }

        for(int i = 0; i < 4; i++){
          int nextR = curR + dr[i];
          int nextC = curC + dc[i];

          int[] nextKeys = new int[1 << 6];
          Arrays.fill(nextKeys, -1);

          if(nextR < 0 || nextR >= N || nextC < 0 || nextC >= M){
            continue;
          }
          if(map[nextR][nextC]=='#') continue;
          if(map[nextR][nextC] >= 'a' && map[nextR][nextC] <= 'f'){
            int nowKey = 1 << (map[nextR][nextC]-'a');
            for(int k = 0; k < (1<<6); k++) {
              // 도달 못한 키
              if(curKeys[k]==-1) continue;
              // 도달했다면 지금 얻은 nowKey를 가진걸로 업데이트
              int nextKey = k|nowKey;
              if (visited[nextR][nextC].keys[nextKey] != -1) continue;

              nextKeys[nextKey] = curKeys[k] + 1;
              visited[nextR][nextC].keys[nextKey] = nextKeys[nextKey];

              dq.offerLast(new Point(nextR, nextC, nextKeys));
            }
          }

          if (map[nextR][nextC] >= 'A' && map[nextR][nextC] <= 'F') {
            int needKey = 1 << (map[nextR][nextC] - 'A');

            for (int k = 0; k < (1 << 6); k++) {
              if (curKeys[k] == -1) continue;
              if ((k & needKey) != 0) {
                if (visited[nextR][nextC].keys[k] != -1) continue;
                nextKeys[k] = curKeys[k] + 1;
                visited[nextR][nextC].keys[k] = nextKeys[k];

                dq.offerLast(new Point(nextR, nextC, nextKeys));
              }
            }
          }
          if(map[nextR][nextC]=='.'||map[nextR][nextC]=='0'||map[nextR][nextC]=='1'){
            for(int k = 0; k < (1<<6); k++){
              if(curKeys[k]==-1) continue;
              if(visited[nextR][nextC].keys[k] != -1){
                continue;
              }
              nextKeys[k] = curKeys[k] + 1;
              visited[nextR][nextC].keys[k] = nextKeys[k];
              dq.offerLast(new Point(nextR, nextC, nextKeys));
            }
          }
        }
      }
      return -1;
    }
}