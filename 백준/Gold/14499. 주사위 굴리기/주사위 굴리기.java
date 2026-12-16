import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int diceX = Integer.parseInt(st.nextToken());
        int diceY = Integer.parseInt(st.nextToken());
        int commandCnt = Integer.parseInt(st.nextToken());

        int[][] map = new int[N][M];
        int[] dice = new int[6]; // 좌표를 고정으로 한다면? (ex. 맨아래는 무조건 0, 맨 위는 무조건 5)
        int[] preDice = new int[6];
        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < commandCnt; i++) {
            int cmd = Integer.parseInt(st.nextToken());

            // 동
            if(cmd == 1) {
                // 1. map 안에서 움직이는지 체크
                if(diceY + 1 >= M) continue;
                // 2. 주사위, map 값 갱신
                diceY += 1;
                preDice = dice.clone();
                if(map[diceX][diceY] == 0) {
                    dice[0] = preDice[1];
                    map[diceX][diceY] = dice[1];
                }
                else {
                    dice[0] = map[diceX][diceY];
                    map[diceX][diceY] = 0;
                }
                dice[1] = preDice[5];
                dice[5] = preDice[2];
                dice[2] = preDice[0];
                // 3. 가장 위(5) 출력
                System.out.println(dice[5]);
            }
            // 서
            else if(cmd == 2) {
                // 1. map 안에서 움직이는지 체크
                if(diceY - 1 < 0) continue;
                // 2. 주사위, map 값 갱신
                diceY -= 1;
                preDice = dice.clone();
                if(map[diceX][diceY] == 0) {
                    dice[0] = preDice[2];
                    map[diceX][diceY] = dice[2];
                }
                else {
                    dice[0] = map[diceX][diceY];
                    map[diceX][diceY] = 0;
                }
                dice[2] = preDice[5];
                dice[5] = preDice[1];
                dice[1] = preDice[0];
                // 3. 가장 위(5) 출력
                System.out.println(dice[5]);
                
            }
            // 북
            else if(cmd == 3) {
                // 1. map 안에서 움직이는지 체크
                if(diceX - 1 < 0) continue;
                // 2. 주사위, map 값 갱신
                diceX -= 1;
                preDice = dice.clone();
                if(map[diceX][diceY] == 0) {
                    dice[0] = preDice[3];
                    map[diceX][diceY] = dice[3];
                }
                else {
                    dice[0] = map[diceX][diceY];
                    map[diceX][diceY] = 0;
                }
                dice[3] = preDice[5];
                dice[5] = preDice[4];
                dice[4] = preDice[0];
                // 3. 가장 위(5) 출력
                System.out.println(dice[5]);
                
            }
            // 남
            else {
                // 1. map 안에서 움직이는지 체크
                if(diceX + 1 >= N) continue;
                // 2. 주사위, map 값 갱신
                diceX += 1;
                preDice = dice.clone();
                if(map[diceX][diceY] == 0) {
                    dice[0] = preDice[4];
                    map[diceX][diceY] = dice[4];
                }
                else {
                    dice[0] = map[diceX][diceY];
                    map[diceX][diceY] = 0;
                }
                dice[4] = preDice[5];
                dice[5] = preDice[3];
                dice[3] = preDice[0];
                // 3. 가장 위(5) 출력
                System.out.println(dice[5]);
            }
        }
        
    }
}