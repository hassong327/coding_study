import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      
      int N = Integer.parseInt(st.nextToken());
      int r = Integer.parseInt(st.nextToken());
      int c = Integer.parseInt(st.nextToken());

      int answer = recursiveFunction(N, r, c);
      System.out.println(answer);
    }

    public static int recursiveFunction(int N, int r, int c){
      if(N==0) return 0;

      // 4개의 사분면 중에 어디에 위치할건지
      int half = (int)Math.pow(2, N-1);
      int half_half = 2 * (r/half) + (c/half);

      return half * half * half_half + recursiveFunction(N-1, r%half, c%half);
    }
}