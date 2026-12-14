import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[] cost;
    static ArrayList<Integer>[] arr;
    static int[] indegree;
    static int[] time;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        cost = new int[N+1];
        arr = new ArrayList[N+1];
        indegree = new int[N+1];
        time = new int[N+1];

        for(int i = 0; i < N+1; i++){
            arr[i] = new ArrayList<>();
        }
        for(int i = 1; i < N+1; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            cost[i] = Integer.parseInt(st.nextToken());
            while(st.hasMoreTokens()) {
                int tmp = Integer.parseInt(st.nextToken());
                if(tmp==-1) break;
                arr[i].add(tmp);
            }
        }

        for(int i = 1; i < N+1; i++){
            indegree[i] = arr[i].size();
        }
        topologicalSort();
        for(int i = 1; i < N +1; i++){
            System.out.println(time[i]);
        }
        
    }
    public static void topologicalSort(){
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        int cnt;
        for(int i = 1; i < N+1; i++){
            if(indegree[i]==0){
                time[i] = cost[i];
                dq.offerLast(i);
            }
        }
        while(!dq.isEmpty()){
            int cur = dq.pollFirst();
            //System.out.println(cur);
            for(int i = 1; i < N+1; i++){
                if(i!=cur && arr[i].contains(cur)){
                    indegree[i]--;
                    time[i] = Math.max(time[i], time[cur]+cost[i]);
                    if(indegree[i]==0){
                        dq.offerLast(i);
                    }
                }
            }            
        }
    }
    
}