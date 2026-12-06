import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int twoNum = 0;
      int fiveNum = 0;

      int N = Integer.parseInt(br.readLine());

      for(int i = 1; i < N+1; i++){
        twoNum += dividing(i, 2);
        fiveNum += dividing(i, 5);
      }

      System.out.println(Math.min(twoNum, fiveNum));
    }

    public static int dividing(int target, int d){
      int count = 0;
      while(target%d==0){
        target /= d;
        count++;
      }
      return count;
    }
}