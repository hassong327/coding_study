import java.util.*;
import java.io.*;

public class Main {
  public static class Point{
    int x, y;
    public Point(int x, int y){
      this.x = x;
      this.y = y;
    }
  }
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int N = Integer.parseInt(br.readLine());
      PriorityQueue<Point> pq = new PriorityQueue<>(Comparator.comparingInt((Point p) -> p.x).thenComparingInt(p -> p.y));
      for(int i = 0; i < N; i++){
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        pq.offer(new Point(x, y));
      }
      
      while(!pq.isEmpty()){
        Point p = pq.poll();
        System.out.println(p.x+" "+p.y);
      }

    }
}