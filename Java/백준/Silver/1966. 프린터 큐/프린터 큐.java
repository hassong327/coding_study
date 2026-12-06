import java.util.*;
import java.io.*;

public class Main {
  public static class Point{
    int idx, value;
    public Point(int idx, int value){
      this.idx = idx;
      this.value = value;
    }
  }
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int T = Integer.parseInt(br.readLine());
      for(int tc = 0; tc < T; tc++){
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        ArrayDeque<Point> dq = new ArrayDeque<>();

        st = new StringTokenizer(br.readLine());
        
        for(int i = 0; i < N; i++){          
          int tmp = Integer.parseInt(st.nextToken());
          pq.add(tmp);
          dq.offerLast(new Point(i, tmp));
        }
        //System.out.println("pq: "+pq.size()+", dq: "+dq.size());

        int count = 0;
        while(!dq.isEmpty()){
          Point cur = dq.pollFirst();
          int mostImport = pq.poll();

          if(cur.value==mostImport){
            count++;
            if(cur.idx==M){
              System.out.println(count);
              break;
            }
          }

          else{
            dq.offerLast(cur);
            pq.offer(mostImport);
          }
        }
        
      }
    }
}