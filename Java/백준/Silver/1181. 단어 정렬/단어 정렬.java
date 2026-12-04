import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int N = Integer.parseInt(br.readLine());

      TreeSet<String> ts = new TreeSet<>();
      PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt((String p) -> p.length())
                                                    .thenComparing(p->p));

      for(int i = 0; i < N; i++){
        int prevLength = ts.size();
        String thisStr = br.readLine();
        ts.add(thisStr);
        if(prevLength==ts.size()){
          continue;
        }
        pq.offer(thisStr);
      }

      while(!pq.isEmpty()){
        System.out.println(pq.poll());
      }
    }
}