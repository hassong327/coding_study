import java.util.*;
import java.io.*;

class Main {
    static int N, M;

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int answer = 0;

    static ArrayList<int[]> available = new ArrayList<>();
    static int[][] hosu;

    public static class Point {
        int r, c;
        int greenStep;
        int redStep;

        public Point(int r, int c, int greenStep, int redStep){
            this.r = r;
            this.c = c;
            this.greenStep = greenStep;
            this.redStep = redStep;
        }
    }

    static Point[][] map;
    static int[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        int greenNum = Integer.parseInt(st.nextToken());
        int redNum = Integer.parseInt(st.nextToken());

        map = new Point[N][M];
        hosu = new int[N][M];

        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < M; j++){
                int tmp = Integer.parseInt(st.nextToken());

                hosu[i][j] = tmp;
                map[i][j] = new Point(i, j, -1, -1);

                if(tmp == 2){
                    available.add(new int[]{i, j});
                }
            }
        }

        visited = new int[available.size()];

        dfs(0, greenNum, redNum);

        System.out.println(answer);
    }
    // red와 green을 dfs 기반으로 초기 위치 배정 -> 그리고 bfs로 floodfill? 시키기
    public static void dfs(int idx, int green, int red){
        // 다 배정했을 경우
        if(green==0 && red==0){
            bfs();
            return;
        }

        // 일단 넘기다가 남은 자리가 부족할 경우 -> 가지치기
        if(available.size() < green + red + idx){
            return;
        }

        visited[idx] = 0;
        dfs(idx + 1, green, red);

        if(green>0){
            visited[idx] = 1;
            dfs(idx + 1, green-1, red);
            visited[idx] = 0;
        }

        if(red>0){
            visited[idx] = 2;
            dfs(idx + 1, green, red-1);
            visited[idx] = 0;
        }
        
    }
    
    // redStep과 greenStep이 동일할 경우에 해당 자리에 꽃이라고 판단.
    public static void bfs(){
        ArrayDeque<Point> dq = new ArrayDeque<>();
        for(int i = 0; i < N; i++){
            for(int j = 0; j < M; j++){
                map[i][j].greenStep = -1;
                map[i][j].redStep = -1;
            }
        }
        
        for(int i = 0; i < available.size(); i++){
            if(visited[i]==0){
                continue;
            }
            
            int r = available.get(i)[0];
            int c = available.get(i)[1];
            
            if(visited[i]==1){
                map[r][c].greenStep = 0;
                dq.offerLast(new Point(available.get(i)[0],available.get(i)[1],0,-1));
            }
            if(visited[i]==2){
                map[r][c].redStep = 0;
                dq.offerLast(new Point(available.get(i)[0],available.get(i)[1],-1,0));
            }
        }
        
        int cnt = 0;
        while(!dq.isEmpty()){
            Point cur = dq.pollFirst();
            int curR = cur.r;
            int curC = cur.c;
            int gStep = cur.greenStep;
            int rStep = cur.redStep;

            if(hosu[curR][curC]==0) continue;
            
            if(gStep != -1 && rStep != -1 && gStep==rStep){
                cnt++;
                continue;
            }
            
                
            for(int i = 0; i < 4; i++){
                int nextR = curR + dr[i];
                int nextC = curC + dc[i];
                
                if(nextR >= 0 && nextR < N && nextC >= 0 && nextC < M){
                    Point next = map[nextR][nextC];
                    if(hosu[nextR][nextC]==0) continue;

                    // 현재 보고 있는 색상이 흐르고 있다면
                    if(gStep != -1){
                        // 그런데 다음 step에서 -1이라면
                        if(next.greenStep == -1){
                            // 그리고 빨간색도 안흘렀으면 초록색이 점유 가능
                            if(next.redStep == -1){
                                next.greenStep = gStep + 1;
                                dq.offerLast(next);
                            }
                            // 그런데 상대 색상이 있는데, green이 들어갔을 때
                            // 동일한 step이 될 수 있다면? -> 꽃!
                            else if(next.redStep == gStep + 1){
                                next.greenStep = gStep + 1;
                            }
                        }
                    }

                    else if(rStep != -1){
                        if(next.redStep == -1){
                            if(next.greenStep == -1){
                                next.redStep = rStep + 1;
                                dq.offerLast(next);
                            }
                            else if(next.greenStep == rStep + 1){
                                next.redStep = rStep + 1;
                            }
                        }
                    }
                }
            }
        }
        answer = Math.max(answer, cnt);
    }
}