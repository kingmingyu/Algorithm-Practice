import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] dx = new int[] {-1, 0, 1, 0};
    static int[] dy = new int[] {0, 1, 0, -1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        // 0: 북, 1: 동, 2: 남, 3: 서
        int d = Integer.parseInt(st.nextToken());
        
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int answer = 0;
        while(true) {
            // 1. 현재 칸이 청소 되어있는지 확인
            if(map[r][c] == 0) {
                answer++;
                map[r][c] = 2;
            }

            // 2. 반시계 방향으로 청소할 곳이 있는지 확인
            boolean isGo = false;
            for(int i = 0; i < 4; i++) {
                d = (d + 3) % 4;
                int curR = r + dx[d];
                int curC = c + dy[d];

                // 3. 있다면 해당칸으로 전진
                if(map[curR][curC] == 0) {
                    r = curR; c = curC;
                    isGo = true;
                    break;
                }
            }
            
            // 4. 없다면 후진
            boolean isStop = false;
            if(isGo == false) {
                r -= dx[d];
                c -= dy[d];

                if(map[r][c] == 1) {
                    isStop = true;
                }
            }

            // 벽이면 정지
            if(isStop == true) break;
        }

        System.out.println(answer);
    }
}