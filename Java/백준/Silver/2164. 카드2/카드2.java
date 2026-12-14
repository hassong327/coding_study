import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int N = Integer.parseInt(br.readLine());
      
      ArrayDeque<Integer> dq = new ArrayDeque<>();
      for(int i = 1;  i < N+1; i++){
        dq.offerLast(i);
      }

      while(!dq.isEmpty()){
        if(dq.size()==1){
          System.out.println(dq.pollFirst());
          break;
        }
        int cur = dq.pollFirst();
        int tmp = dq.pollFirst();
        dq.offerLast(tmp);
      }
    }
}