import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] timeArr;
    static int[] moneyArr;
    static int day;
    static int answer; static int cur;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        day = Integer.parseInt(br.readLine());
        timeArr = new int[day + 1];
        moneyArr = new int[day + 1];
        answer = 0; cur = 0;
        
        for(int i = 1; i <= day; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            timeArr[i] = Integer.parseInt(st.nextToken());
            moneyArr[i] = Integer.parseInt(st.nextToken());
        }

        dfs(1);

        System.out.println(answer);
    }
    static void dfs(int s) {
        answer = Math.max(answer, cur);

        for(int i = s; i <= day; i++) {
            if(i + timeArr[i] - 1 <= day) {
                cur += moneyArr[i];
                dfs(i + timeArr[i]);
                cur -= moneyArr[i];
            }
        }
    }
}