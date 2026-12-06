import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p));

      int N = Integer.parseInt(br.readLine());

      ArrayList<Integer> arrList = new ArrayList<>();

      for(int i = 0; i < N; i++){
        arrList.add(Integer.parseInt(br.readLine()));
      }

      Collections.sort(arrList);

      for(int i : arrList){
        System.out.println(i);
      }

      // int[] arr = new int[N];

      // for(int i = 0; i < N; i++){
      //   arr[i] = Integer.parseInt(br.readLine());
      // }

      // Arrays.sort(arr);
      // for(int i : arr){
      //   System.out.println(i);
      // }

      // for(int i = 0; i < N; i++){
      //   int tmp = Integer.parseInt(br.readLine());
      //   pq.offer(tmp);
      // }

      // for(int i : pq){
      //   System.out.println(i);
      // }

      // while(!pq.isEmpty()){
      //   System.out.println(pq.poll());
      // }
    }
}