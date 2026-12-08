import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

      while(true){
        String str = br.readLine();
        ArrayDeque<Character> dq = new ArrayDeque<>();
        if(str.equals(".")){
          return;
        }
        for(int i = 0; i < str.length(); i++){
          char tmp = str.charAt(i);
          if(tmp == '[' || tmp == ']' || tmp =='(' || tmp == ')'){
            dq.offerLast(tmp);
          }
        }

        if(dq.size()%2==1){
          System.out.println("no");
          continue;
        }

        ArrayDeque<Character> answer = new ArrayDeque<>();
        boolean ok = true;
        while(!dq.isEmpty()){
          char tmp = dq.pollFirst();
          if(tmp=='('){
            answer.offerLast(')');
          }
          else if(tmp == '['){
            answer.offerLast(']');
          }
          else{
            if(answer.isEmpty() || tmp!=answer.pollLast()){
              ok = false;
              break;
            }
          }
        }
        if(ok && answer.isEmpty()){
          System.out.println("yes");
        }
        else {
          System.out.println("no");
        }
        

      }
    }
}