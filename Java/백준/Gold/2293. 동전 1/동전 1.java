import java.util.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {

    static int N;
    static int K;
    static int[] coins;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        // 동전 가치 입력
        coins = new int[N];
        for(int i = 0; i < N; i++){
            coins[i] = Integer.parseInt(br.readLine());
        }

        // 중복 포함인 냅색 -> 1차원배열 + 순방향 순회
        // 동일 동전 개수인데 순서 다른 건 같은 경우로 체크 -> 코인 종류 기준 완탐하면 될 듯?
        int answer = duplicateNapsack();
        System.out.println(answer);
        
    }

    public static int duplicateNapsack(){
        int[] arr = new int[K+1];
        arr[0]=1;
        for(int i = 0; i < N; i++){
            for(int j = 0; j <= K; j++){
                if(j >= coins[i]){
                    arr[j] += arr[j-coins[i]];
                }
            }
        }
        //System.out.println(Arrays.toString(arr));
        return arr[K];
    }
}