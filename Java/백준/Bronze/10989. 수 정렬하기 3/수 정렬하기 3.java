import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int[] arr = new int[10_001];
      int N = Integer.parseInt(br.readLine());
      
      for(int i = 0; i < N; i++){
        int tmp = Integer.parseInt(br.readLine());
        arr[tmp] = arr[tmp]+1;
      }
      
      BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i = 0; i <= 10_000; i++){
        if(arr[i]!=0){
          for(int j = 0; j < arr[i]; j++){
            bw.write(i+"\n");
          }
        }
      }
      bw.flush();
    }
}