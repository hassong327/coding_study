import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean asc = true;
        boolean desc = true;

        for(int i = 0; i < 8; i++){
            int num = Integer.parseInt(st.nextToken());

            if(num != i+1){
                asc = false;
            }

            if(num != 8-i){
                desc = false;
            }
        }

        if(asc){
            System.out.println("ascending");
        }
        else if(desc){
            System.out.println("descending");
        }
        else{
            System.out.println("mixed");
        }
    }
}