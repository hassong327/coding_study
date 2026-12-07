import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int N = Integer.parseInt(br.readLine());

      ArrayDeque<Integer> dq = new ArrayDeque<>();
      for(int i = 0; i < N; i++){
        StringTokenizer st = new StringTokenizer(br.readLine());
        String order = st.nextToken();
        if(order.equals("push")){
          int X = Integer.parseInt(st.nextToken());
          dq.offerLast(X);
        }
        else if(order.equals("pop")) System.out.println(dq.size()==0?-1:dq.pollFirst());
        else if(order.equals("size")) System.out.println(dq.size());
        else if(order.equals("empty")) System.out.println(dq.size()==0?1:0);
        else if(order.equals("front")) System.out.println(dq.size()==0?-1:dq.peekFirst());
        else if(order.equals("back")) System.out.println(dq.size()==0?-1:dq.peekLast());
      }
    }
}