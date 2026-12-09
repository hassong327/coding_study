import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
      HashMap<String, String> hm = new HashMap<>();
      StringTokenizer st = new StringTokenizer(br.readLine());
      int N = Integer.parseInt(st.nextToken());
      int M = Integer.parseInt(st.nextToken());
      for(int i = 1; i <= N; i++){
        String name = br.readLine();
        hm.put(String.valueOf(i), name);
        hm.put(name, String.valueOf(i));
      }
      for(int i = 0; i < M; i++){
        String question = br.readLine();
        bw.write(hm.get(question) + "\n");
      }
      bw.flush();
    }
}