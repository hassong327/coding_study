import java.util.*;
import java.io.*;

public class Main {
  public static class Point{
    boolean minus;
    int value;
    public Point(boolean minus, int value){
      this.minus = minus;
      this.value = value;
    }
  }
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      String str = br.readLine();
      
      ArrayList<Point> arr = new ArrayList<>();
      String strBuffer = "";
      int idx = 0;
      boolean minus = false;
      while(idx < str.length()){
        char ch = str.charAt(idx);

        if(Character.isDigit(ch)){
          strBuffer+=ch;
        }
        else{
          if(ch=='-'){
            arr.add(new Point(minus, Integer.parseInt(strBuffer)));
            minus = true;
            strBuffer = "";
          }
          else{
            arr.add(new Point(minus, Integer.parseInt(strBuffer)));
            minus=false;
            strBuffer = "";
          }
        }
        idx++;
      }
      arr.add(new Point(minus, Integer.parseInt(strBuffer)));
      int answer = 0;
      int tmp = 0;
      boolean minusing = false;
        for(Point p : arr){
          if(p.minus){
            minusing = true;
          }

          if(minusing){
            answer -= p.value;
          }
          else{
            answer += p.value;
          }
        }
      System.out.println(answer);
    }
}