import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 2번째랑 6번째를 check해야함.
        int[][] t = new int[4][8];

        for(int i = 0; i < 4; i++) {
            String cur = br.readLine();
            for(int j = 0; j < 8; j++) {
                t[i][j] = cur.charAt(j) - '0';
            }
        }

        int cmd = Integer.parseInt(br.readLine());
        for(int i = 0; i < cmd; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int tn = Integer.parseInt(st.nextToken()) - 1;
            int d = Integer.parseInt(st.nextToken());

            // 0: 회전 안 함, 1: 시계, -1: 반시계
            int[] directions = new int[4];
            directions[tn] = d;

            // 현재 톱니바퀴 기준 오른쪽 톱니바퀴 회전
            int rd = d;
            for(int j = tn; j < 3; j++) {
                // 현재 톱니바퀴와 같은 극이라면 회전 중지
                if(t[j][2] == t[j+1][6]) break;
                // 다른 극이라면 회전 진행
                else {
                    directions[j+1] = -directions[j];
                }
            }
            // 현재 톱니바퀴 기준 왼쪽 톱니바퀴 회전
            int ld = d;
            for(int j = tn; j > 0; j--) {
                // 현재 톱니바퀴와 같은 극이라면 회전 중지
                if(t[j][6] == t[j-1][2]) break;
                // 다른 극이라면 회전 진행
                else {
                    directions[j-1] = -directions[j];
                }
            }

            // 모든 톱니바퀴 회전
            for (int j = 0; j < 4; j++) {
                if (directions[j] != 0) {
                    t[j] = Rotation(t[j], directions[j]);
                }
            }
        }

        // 정답 출력(0번째가 S(1)인 경우 1, 2, 4, 8점 추가)
        int answer = 0;
        for(int i = 0; i < 4; i++) {
            if(t[i][0] == 1) {
                answer += (int)Math.pow(2, i);
            }
        }

        System.out.println(answer);
    }

    static int[] Rotation(int[] t, int direction) {
        int[] rt = new int[8];

        for (int i = 0; i < 8; i++) {
            rt[(i + direction + 8) % 8] = t[i];
        }
    
        return rt;
    }
}