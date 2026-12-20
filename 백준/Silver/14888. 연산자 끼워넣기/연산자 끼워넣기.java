import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int n;
    static int max;
    static int min;
    static int[] numArr;
    static int[] cmd;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        numArr = new int[n];
        for(int i = 0; i < n; i++) {
            numArr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        // 0(+) / 1(-) / 2(*) / 3(/)
        cmd = new int[4];
        for(int i = 0; i < 4; i++) {
            cmd[i] = Integer.parseInt(st.nextToken());
        }

        max = Integer.MIN_VALUE; min = Integer.MAX_VALUE;
        // dfs + 백트래킹으로 모든 조합 탐색
        dfs(numArr[0], 0);

        System.out.println(max);
        System.out.println(min);
    }

    static void dfs(int sum, int idx) {
        if(idx == n-1) {
            max = Math.max(sum, max);
            min = Math.min(sum, min);
            return;
        }

        for(int i = 0; i < 4; i++) {
            if(cmd[i] != 0) {
                if(i == 0) {
                    cmd[i] -= 1;
                    dfs(sum + numArr[idx+1], idx+1);
                    cmd[i] += 1;
                }
                else if(i == 1) {
                    cmd[i] -= 1;
                    dfs(sum - numArr[idx+1], idx+1);
                    cmd[i] += 1;
                }
                else if(i == 2) {
                    cmd[i] -= 1;
                    dfs(sum * numArr[idx+1], idx+1);
                    cmd[i] += 1;
                }
                else {
                    cmd[i] -= 1;
                    dfs(sum / numArr[idx+1], idx+1);
                    cmd[i] += 1;
                }
            }
        }
    }
}