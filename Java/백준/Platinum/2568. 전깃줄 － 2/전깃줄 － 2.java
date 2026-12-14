import java.util.*;
import java.io.*;

public class Main {
    
    public static class Wire{
        int a, b;
        public Wire(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }
    
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        
        int[] lineA = new int[N+1];
        int[] lineA_mem = new int[N+1];
        int[] C = new int[N+1];
        
        int[] index = new int[N+1];
        ArrayList<Wire> wirelist = new ArrayList<>();
        for(int i = 0; i < N; i ++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            
            wirelist.add(new Wire(a, b));
        }
        
        // sort 
        wirelist.sort(Comparator.comparingInt((Wire w) -> w.a));
        
        for(int i = 1; i < N+1; i++) {
            Wire w = wirelist.get(i-1);
            index[i] = w.a;
            lineA[i] = w.b;
        }
        
        int cnt = 0;
        
        for(int i = 1; i < N+1; i++) {
            int tmp;
            
            if(C[cnt]<lineA[i]) {
                tmp = ++cnt;
            }
            
            else {
                int start = 1;
                int end = cnt;
                while(start < end) {
                    int mid = (start+end)/2;
                    if(C[mid] < lineA[i]) {
                        start = mid+1;
                    }
                    else {
                        end = mid;
                    }
                }
                tmp = start;                
            }
             
            C[tmp] = lineA[i];
            lineA_mem[i] = tmp;
            
        }

        System.out.println(N-cnt);
        
        for(int k = N; k > 0; k--) {
            if(lineA_mem[k]==cnt) {
                index[k] = -1;
                cnt--;
            }
        }
        for(int i = 1; i < N+1; i++) {
            if(index[i]!=-1) {
                System.out.println(index[i]);
            }
        }

    }
    
}
