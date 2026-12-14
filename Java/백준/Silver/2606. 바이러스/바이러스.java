import java.util.*;
import java.io.*;

public class Main {
    static boolean[][] graph;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int computerNum = Integer.parseInt(br.readLine());
        int edgeNum = Integer.parseInt(br.readLine());
        
        graph = new boolean[computerNum+1][computerNum+1];
        visited = new boolean[computerNum+1];
        
        for(int i = 0; i < edgeNum; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            graph[s][e] = true;
            graph[e][s] = true;
        }
        System.out.println(bfs(computerNum));
    }
    
    public static int bfs(int computerNum){
        int cnt = 0;
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(1);
        while(!dq.isEmpty()){
            int cur = dq.pollFirst();
            if(visited[cur]==true){
                continue;
            }
            cnt+=1;
            visited[cur] = true;
            for(int i = 1; i < computerNum+1; i++){
                if(i!=cur && graph[cur][i]==true){
                    dq.offerLast(i);
                }
            }
        }
        return cnt-1;
    }
}