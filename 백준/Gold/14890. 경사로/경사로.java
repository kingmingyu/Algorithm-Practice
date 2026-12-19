import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        int[][] map = new int[N][N];
        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int answer = 0;

        // 총 2N개의 길이 존재(가로 N, 세로 N)
        // 1. 가로 길 check
        for(int i = 0; i < N; i++) {
            
            int pre = map[i][0];
            boolean isBreak = false;
            int preLen = 1;
            
            for(int j = 1; j < N; j++) {
                int cur = map[i][j];
                // 1. 단차가 2이상이면 중지
                if(Math.abs(pre - cur) >= 2) {
                    isBreak = true;
                    break;
                }

                // 2. 단차가 없다면 계속 진행
                else if(pre == cur) {
                    pre = cur;
                    preLen ++;
                    continue;
                }

                // 3. 단차가 1이라면 경사로 놓기
                else {
                    // 이전에 경사로를 놓아야 하는 경우
                    if(pre < cur) {
                        // 1. 이전에 경사로를 놓을 공간이 없는 경우
                        if(preLen < L || j - L < 0) {
                            isBreak = true;
                            break;
                        }

                        // 2. 경사로를 놓는 경우
                        pre = cur;
                        preLen = 1;
                        continue;
                    }
                    // 이후에 경사로를 놓아야 하는 경우
                    else {
                        // 1. 이후에 경사로를 놓을 수 없는 경우
                        if(j + L > N) {
                            isBreak = true;
                            break;
                        }
                        // 2. 이후 경사가 존재해 경사로를 놓을 수 없는 경우
                        for(int k = j; k < j + L; k++) {
                            if(map[i][k] != cur) {
                                isBreak = true;
                                break;
                            }
                        }
                        if(isBreak) break;

                        // 3. 경사로를 놓는 경우
                        pre = cur;
                        preLen = 0;
                        j += L - 1;
                    }
                }
            }

            if(isBreak == false) {
                answer++;
            }
        }

        // 2. 세로 길 check
        for(int i = 0; i < N; i++) {
            
            int pre = map[0][i];
            boolean isBreak = false;
            int preLen = 1;
            
            for(int j = 1; j < N; j++) {
                int cur = map[j][i];
                // 1. 단차가 2이상이면 중지
                if(Math.abs(pre - cur) >= 2) {
                    isBreak = true;
                    break;
                }

                // 2. 단차가 없다면 계속 진행
                else if(pre == cur) {
                    pre = cur;
                    preLen ++;
                    continue;
                }

                // 3. 단차가 1이라면 경사로 놓기
                else {
                    // 이전에 경사로를 놓아야 하는 경우
                    if(pre < cur) {
                        // 1. 이전에 경사로를 놓을 공간이 없는 경우
                        if(preLen < L || j - L < 0) {
                            isBreak = true;
                            break;
                        }

                        // 2. 경사로를 놓는 경우
                        pre = cur;
                        preLen = 1;
                        continue;
                    }
                    // 이후에 경사로를 놓아야 하는 경우
                    else {
                        // 1. 이후에 경사로를 놓을 수 없는 경우
                        if(j + L > N) {
                            isBreak = true;
                            break;
                        }
                        // 2. 이후 경사가 존재해 경사로를 놓을 수 없는 경우
                        for(int k = j; k < j + L; k++) {
                            if(map[k][i] != cur) {
                                isBreak = true;
                                break;
                            }
                        }
                        if(isBreak) break;

                        // 3. 경사로를 놓는 경우
                        pre = cur;
                        preLen = 0;
                        j += L - 1;
                    }
                }
            }

            if(isBreak == false) {
                answer++;
            }
        }

        System.out.println(answer);
    }
}