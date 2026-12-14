import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[][] map;

    static int[][] availableMap;

    // visited 필요 없을 것 같기도? <- bfs 돌리면 짜피 floodfill마냥 수행될거니까...?
    // dq에 넣을거고...순차 뺄거고...? ㅇㅋ 일단 안쓰고...
    static boolean[][] visited;

    // 0행 -> 전 단계가 가로
    // 1행 -> 전 단계가 대각선
    // 2행 -> 전 단계가 세로
    // 
    static int[][] dr = {{0, 1, 0}, {0, 1, 1}, {0, 1, 1}};
    static int[][] dc = {{1, 1, 0}, {1, 1, 0}, {0, 1, 0}};
    // 0 -> 가로, 1 -> 대각선, 2 -> 세로
    static int[] nextDir = {0, 1, 2};

    static long[][][] dp;

    public static class Point{
        int r, c, dir;
        public Point(int r, int c, int dir){
            this.r = r;
            this.c = c;
            this.dir = dir;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        
        map = new int[N][N];
        availableMap = new int[N][N];
        dp = new long[N][N][3];
        
        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 0, 1 에서 시작
        // 최종 도착 지점은 N-1, N-1
        availableMap[0][1] = 1;
        //bfs(new Point(0, 1, 0));
        // for(int[] i : availableMap){
        //     System.out.println(Arrays.toString(i));
        // }
        dp[0][1][0] = 1;
        long answer = function();

        System.out.println(answer);

    }

    public static long function(){
        for(int r = 0; r < N; r++){
            for(int c = 1; c < N; c++){
                if(map[r][c]==1){
                    continue;
                }
                if(c+1 < N && map[r][c+1]==0){
                    // 가로로 이동하는 경우에는 
                    // 가로 + 대각선 에서 오는 방향만 받을 수 있음
                    dp[r][c+1][0] += dp[r][c][0] + dp[r][c][1];
                }

                if(r+1 < N && map[r+1][c]==0){
                    dp[r+1][c][2] += dp[r][c][1] + dp[r][c][2];
                }

                if(r+1<N && c+1<N && map[r+1][c+1]==0 && map[r][c+1]==0 && map[r+1][c]==0){
                    dp[r+1][c+1][1] += dp[r][c][0] + dp[r][c][1] + dp[r][c][2];
                }
            }
        }
        return dp[N-1][N-1][0] + dp[N-1][N-1][1] + dp[N-1][N-1][2];
    }


    // 이 풀이는 답이 될 수 없습니다. 90도 수직에서 온 방향을 배제하지 못했기 때문입니다. 하아...
    
    // // 움직일 수 있는 방향 dr, dc는 3행으로 만든다
    // // 0행 -> 가로
    // // 1행 -> 대각선
    // // 2행 -> 세로
    // public static void bfs(Point p){
    //     ArrayDeque<Point> dq = new ArrayDeque<>();
        
        
    //     dq.offerLast(p);
        
    //     while(!dq.isEmpty()){
    //         Point cur = dq.pollFirst();
    //         int curR = cur.r;
    //         int curC = cur.c;
    //         int curDir = cur.dir;

    //         for(int i = 0; i < 3; i++){
    //             int nextR = curR + dr[curDir][i];
    //             int nextC = curC + dc[curDir][i];
    //             if(nextR == curR && nextC == curC) continue;
    //             if(nextR >= 0 && nextR < N && nextC >= 0 && nextC < N){
    //                 if(map[nextR][nextC]==1) continue;
    //                 if(i==1){
    //                     if(map[curR][nextC]==1 || map[nextR][curC]==1) continue;
    //                 }

                    
    //                 //availableMap[nextR][nextC] += availableMap[curR][curC];
    //                 availableMap[nextR][nextC]++;
                    
    //                 dq.offerLast(new Point(nextR, nextC, i));
    //             }
    //         }
    //     }
    // }
}