import java.util.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int N, K, M;
    static int[][] map;

    static int answer = 0;

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static class Point{
        int r, c;
        public Point(int r, int c){
            this.r = r;
            this.c = c;
        }
    }

    public static boolean[] removeArr;
    
    static ArrayList<Point> stones = new ArrayList<>();
    static Point[] startArr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][N];
        startArr = new Point[K];

        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==1){
                    stones.add(new Point(i, j));
                }
            }
        }
        removeArr = new boolean[stones.size()];
        for(int i = 0; i < K; i++){
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            startArr[i] = new Point(r-1, c-1);
        }

        dfs(M, 0);

        System.out.println(answer);

    }

    public static void dfs(int restRemove, int idx){
        if(restRemove==0){
            bfs();
            return;
        }
        if(removeArr.length - idx < restRemove){
            return;
        }
        removeArr[idx] = false;
        dfs(restRemove, idx+1);
        removeArr[idx] = true;
        dfs(restRemove-1, idx+1);
        removeArr[idx] = false;
    }
    
    public static void bfs(){
        ArrayDeque<Point> dq = new ArrayDeque<>();
        int[][] thisMap = new int[N][N];
        for(int r = 0; r < N; r++){
            for(int c = 0; c < N; c++){
                thisMap[r][c] = map[r][c];
            }
        }
        for(int i = 0; i < removeArr.length; i++){
            if(removeArr[i]==true){
                int r = stones.get(i).r;
                int c = stones.get(i).c;
                thisMap[r][c] = 0;
            }
        }
        
        for(Point p : startArr){
            dq.offerLast(new Point(p.r, p.c));
        }
        int cnt = 0;
        boolean[][] visited = new boolean[N][N];
        while(!dq.isEmpty()){
            Point cur = dq.pollFirst();
            int curR = cur.r;
            int curC = cur.c;
            if(visited[curR][curC]==true){
                continue;
            }
            visited[curR][curC] = true;
            cnt++;
            
            for(int i = 0; i < 4; i++){
                int nextR = curR + dr[i];
                int nextC = curC + dc[i];
                if(nextR >= 0 && nextR < N && nextC >= 0 && nextC < N){
                    if(thisMap[nextR][nextC]==1){
                        continue;
                    }
                    if(visited[nextR][nextC]==false){
                        dq.offerLast(new Point(nextR, nextC));
                    }
                }
            }
        }
        answer = Math.max(answer, cnt);
    }
}