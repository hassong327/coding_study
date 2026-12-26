import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int M = Integer.parseInt(br.readLine());
      
      HashSet<Integer> hset = new HashSet<>();
      boolean[] arr = new boolean[21];
      BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i = 0; i < M; i++){
        StringTokenizer st = new StringTokenizer(br.readLine());  
        String str = st.nextToken();
        if(str.equals("all")){
          for(int k = 1; k < 21; k++ ){
            arr[k] = true;
          }
          continue;
        }
        else if(str.equals("empty")){
          arr = new boolean[21];
          continue;
        }
        int num = Integer.parseInt(st.nextToken());

        if(str.equals("add")){
          arr[num] = true;
        }
        else if(str.equals("check")){
          if(arr[num]){
            bw.write("1\n");
          }
          else{
            bw.write("0\n");
          }
        }
        else if(str.equals("toggle")){
          if(arr[num]){
            arr[num] = false;
          }
          else{
            arr[num] = true;
          }
        }
        else if(str.equals("remove")){
          arr[num] = false;
        }
      }
      bw.flush();
    }
}