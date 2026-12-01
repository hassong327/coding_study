import java.util.*;
import java.io.*;

class Main {
    static int N, M, X;
    static int[][] costMap;

    static boolean[][] visited;
    static int[][] dijkstraMap;

    public static class Point{
        int start, end, cost;
        public Point(int start, int end, int cost){
            this.start = start;
            this.end = end;
            this.cost = cost;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        costMap = new int[N+1][N+1];
        dijkstraMap = new int[N+1][N+1];
        for(int[] arr : dijkstraMap){
            Arrays.fill(arr, Integer.MAX_VALUE);
        }

        
        visited = new boolean[N+1][N+1];
        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());
            // 도로 하나니까 max 안해도 됨
            costMap[start][end] = cost;
        }
        for(int i = 1; i < N+1; i++){
            dijkstra(i);
        }
        int maxi = 0;
        for(int i = 1; i < N+1; i++){
            int tmp = dijkstraMap[i][X] + dijkstraMap[X][i];
            if(maxi < tmp){
                maxi = tmp;
            }
        }
        System.out.println(maxi);

        
        
    }
    public static void dijkstra(int start){
        PriorityQueue<Point> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p.cost));
        dijkstraMap[start][start] = 0;
        visited[start][start] = true;
        for(int i = 0; i < N+1; i++){
            if(i==start) continue;
            if(costMap[start][i]==0) continue;
            pq.offer(new Point(start, i, costMap[start][i]));
        }
        while(!pq.isEmpty()){
            Point cur = pq.poll();
            if(visited[start][cur.end]==true){
                continue;
            }
            visited[start][cur.end] = true;
            dijkstraMap[start][cur.end] = cur.cost;

            for(int i = 1; i < N+1; i++){
                if(visited[start][i]) continue;
                if(costMap[cur.end][i] == 0) continue;

                int nextCost = cur.cost + costMap[cur.end][i];
                if(nextCost < dijkstraMap[start][i]){
                    dijkstraMap[start][i] = nextCost;
                    pq.offer(new Point(cur.end, i, nextCost));
                }
            }
        }
    }
}