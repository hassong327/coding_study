
import java.io.*;

public class Main {

    static int[] makePi(String p) {
        int[] pi = new int[p.length()];

        int j = 0;

        for(int i = 1; i < p.length(); i++) {

            while(j > 0 && p.charAt(i) != p.charAt(j)) {
                j = pi[j-1];
            }

            if(p.charAt(i) == p.charAt(j)) {
                j++;
                pi[i] = j;
            }
        }

        return pi;
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String text = br.readLine();
        String p = br.readLine();

        int[] pi = makePi(p);

        int cnt = 0;
        int j = 0;

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < text.length(); i++) {

            while(j > 0 && text.charAt(i) != p.charAt(j)) {
                j = pi[j-1];
            }

            if(text.charAt(i) == p.charAt(j)) {
                j++;
            }

            if(j == p.length()) {
                cnt++;

                sb.append(i - p.length() + 2);
                sb.append(" ");

                j = pi[j-1];
            }
        }

        System.out.println(cnt);
        System.out.println(sb);
    }
}
