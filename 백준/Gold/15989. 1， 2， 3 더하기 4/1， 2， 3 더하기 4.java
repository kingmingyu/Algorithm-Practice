import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        for(int i = 0; i < tc; i++) {
            // 1 <= n <= 10000
            int n = Integer.parseInt(br.readLine());

            // 1,2,3으로 만들 수 있는 수 조합 탐색
            // dp를 이용??
            int[] dp = new int[n+1];
            dp[0] = 1;

            for(int j = 1; j <= 3; j++) {
                for(int k = j; k <= n; k++) {
                    dp[k] += dp[k - j];
                }
            }

            // 정답 출력
            System.out.println(dp[n]);
        }
    }
}