import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int T = Integer.parseInt(br.readLine());

      for(int tc = 0; tc < T; tc++){
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int answer = 1;
        if(A == 0){

        }
        for(int i = 0; i < B; i++){
          answer *= A;
          answer %= 10;
        }
        System.out.println(answer==0?10:answer);
      }
    }
}