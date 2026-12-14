import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testN = Integer.parseInt(br.readLine());

        // 시험자 수 입력받기
        int[] peopleArr = new int[testN];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < testN; i++) {
            peopleArr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        int checker1 = Integer.parseInt(st.nextToken());
        int checker2 = Integer.parseInt(st.nextToken());

        long answer = 0;
        for(int i = 0; i < testN; i++) {
            int cur = peopleArr[i];

            // 총 감독관
            answer++;
            cur -= checker1;
            // 부 감독관
            if(cur <= 0) continue;
            if(cur % checker2 > 0) {
                answer += cur / checker2 + 1;
            }
            else {
                answer += cur / checker2;
            }
        }

        System.out.println(answer);
    }
}