import java.util.*;
import java.io.*;

class Main {
    static int[][] map = new int[5][9];
    static boolean[] visited = new boolean[13];
    static boolean ok = false;

    public static class Point{
        int r, c;
        public Point(int r, int c){
            this.r = r;
            this.c = c;
        }
    }
    
    static Point[][] arr = {
        {new Point(1, 1), new Point(1, 3), new Point(1, 5), new Point(1, 7)},
        {new Point(3, 1), new Point(3, 3), new Point(3, 5), new Point(3, 7)},
        {new Point(1, 1), new Point(2, 2), new Point(3, 3), new Point(4, 4)},
        {new Point(1, 7), new Point(2, 6), new Point(3, 5), new Point(4, 4)},
        {new Point(0, 4), new Point(1, 3), new Point(2, 2), new Point(3, 1)},
        {new Point(0, 4), new Point(1, 5), new Point(2, 6), new Point(3, 7)}
    };

    static ArrayDeque<Point> dq = new ArrayDeque<>();
        
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        for (int i = 0; i < 5; i++) {
            String tmp = br.readLine();
            
            for (int j = 0; j < 9; j++) {
                char ch = tmp.charAt(j);
                if (ch == '.') {
                    map[i][j] = -1;
                } else if (ch == 'x') {
                    map[i][j] = 0;
                    dq.offerLast(new Point(i, j));
                } else {
                    map[i][j] = ch - 'A' + 1;
                    visited[map[i][j]] = true;
                }
            }
        }

        dfs(null);

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 9; j++){
                if(map[i][j]==-1){
                    System.out.print('.');
                }
                else{
                    System.out.print((char)('A'+map[i][j]-1));
                }
            }
            System.out.println();
        }
        
    }

    public static void dfs(Point prev){
        for(int i = 0; i < 6; i++){
            
            int sum = 0;
            int usedNum = 0;
            boolean skip = false;
            if(prev!=null) skip = true;
            

            for(Point cur : arr[i]){

                if(prev!=null && cur.r==prev.r && cur.c==prev.c){
                    skip = false;
                }
                
                sum += map[cur.r][cur.c];
                if(map[cur.r][cur.c]==0){
                    usedNum++;
                }
            }
            
            if(skip==true) continue;
            
            if((usedNum == 0 && sum != 26) || (usedNum>0 && sum==26) || sum>26) return;
        }
        
        if(dq.isEmpty()){
            ok = true;
            return;
        }
        
        Point p = dq.pollFirst();
        for(int i = 1; i <= 12; i++){
            if(visited[i]==true) continue;
            map[p.r][p.c] = i;
            visited[i] = true;
            dfs(p);
            if(ok==true){
                return;
            }
            map[p.r][p.c] = 0;
            visited[i] = false;
        }
        dq.offerFirst(p);
    }
}