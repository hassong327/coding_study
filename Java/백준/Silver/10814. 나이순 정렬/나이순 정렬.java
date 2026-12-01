import java.util.*;
import java.io.*;

class Main {
    public static class Member{
        int age;
        String name;
        int idx;
        public Member(int age, String name, int idx){
            this.age = age;
            this.name = name;
            this.idx = idx;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        PriorityQueue<Member> pq = new PriorityQueue<>(Comparator.comparingInt((Member p) -> p.age)
                                                      .thenComparingInt(p->p.idx)
                                                      );
        int idx = 0;
        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int age = Integer.parseInt(st.nextToken());
            String name = st.nextToken();
            idx++;
            pq.offer(new Member(age, name, idx));
        }
        for(int i = 0; i < N; i++){
            Member m = pq.poll();
            System.out.println(m.age + " " + m.name);
        }
    }
}