import java.util.*;
import java.io.*;

public class Main {
  static int[] dp = new int[100_000*2];
  
  static int subin, sister;
  
  public static class Point{
    int pos, step;
    public Point(int pos, int step){
      this.pos = pos;
      this.step = step;
    }
  }

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());

      subin = Integer.parseInt(st.nextToken());
      sister = Integer.parseInt(st.nextToken());

      // 초기화
      Arrays.fill(dp, -1);

      finding(subin);
      System.out.println(dp[sister]);


    }

    public static void finding(int subin){
      ArrayDeque<Point> dq = new ArrayDeque<>();
      dq.offer(new Point(subin, 0));

      while(!dq.isEmpty()){
        Point cur = dq.pollFirst();
        // 이미 점유라면 늦은 step
        if(dp[cur.pos]!=-1) continue;

        dp[cur.pos] = cur.step;
        if(cur.pos==sister) return;

        int tmp = cur.pos*2;
        if(tmp<sister*2){
          if(dp[tmp]==-1) dq.offerFirst(new Point(tmp, cur.step));
        }

        if(cur.pos+1<=sister){
          dq.offerLast(new Point(cur.pos+1, cur.step+1));
        }
        if(cur.pos-1>=0){
          dq.offerLast(new Point(cur.pos-1, cur.step+1));
        }
      }
    }
}