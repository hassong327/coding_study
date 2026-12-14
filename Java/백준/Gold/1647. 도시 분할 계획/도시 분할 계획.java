import java.util.*;
import java.io.*;

public class Main {
    static int N, M;
    
    static int[] parent;
    static int[] size;

    public static class Edge {
        int s, e, cost;
        public Edge(int s, int e, int cost){
            this.s = s;
            this.e = e;
            this.cost = cost;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        parent = new int[N+1];
        size = new int[N+1];

        for(int i = 1; i < N+1; i++){
            parent[i] = i;
            size[i] = 1;
        }

        Edge[] edges = new Edge[M];

        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());

            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            edges[i] = new Edge(s, e, cost);
        }

        Arrays.sort(edges, (a, b) -> Integer.compare(a.cost, b.cost));

        int answer = 0;
        int cnt = 0;

        for(int i = 0; i < M && cnt < N-2; i++){
            Edge cur = edges[i];

            if(union(cur.s, cur.e)){
                answer += cur.cost;
                cnt++;
            }
        }

        System.out.println(answer);
    }
    

    public static int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    

    public static boolean union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB){
            return false;
        }
        if(size[rootA] < size[rootB]){
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        }
        else{
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
        return true;
    }
}