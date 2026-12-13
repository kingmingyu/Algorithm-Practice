import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] dx = new int[] {1, -1, 0, 0};
    static int[] dy = new int[] {0, 0, 1, -1};
    static char[][] map;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int rR = 0; int cR = 0;
        int rB = 0; int cB = 0;
        map = new char[r][c];
        for(int i = 0; i < r; i++) {
            String row = br.readLine();
            for(int j = 0; j < c; j++) {
                map[i][j] = row.charAt(j);
                if(row.charAt(j) == 'R') {
                    rR = i; cR = j;
                }
                else if(row.charAt(j) == 'B') {
                    rB = i; cB = j;
                }
            }
        }

        // BFS 자료구조
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] {rR, cR, rB, cB, 0});

        // 방문 배열
        boolean[][][][] visited = new boolean[r][c][r][c];
        visited[rR][cR][rB][cB] = true;

        
        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            if(cur[4] == 10) {
                continue;
            }

            for(int i = 0; i < 4; i++) {
                int[] mR = Move(cur[0], cur[1], i);
                int[] mB = Move(cur[2], cur[3], i);

                // 1. 파란공이 들어간 경우
                if(map[mB[0] + dx[i]][mB[1] + dy[i]] == 'O') continue;

                // 2. 빨간공이 들어간 경우(위에서 파란공은 이미 제외)
                if(map[mR[0] + dx[i]][mR[1] + dy[i]] == 'O') {
                    System.out.println(cur[4] + 1);
                    return;
                }

                // 3. 위치가 같은 경우
                if(mR[0] == mB[0] && mR[1] == mB[1]) {
                    if(mR[2] > mB[2]) {
                        mR[0] -= dx[i]; mR[1] -= dy[i];
                    }
                    else {
                        mB[0] -= dx[i]; mB[1] -= dy[i];
                    }
                }
                
                // 4. 이미 방문한 경우
                if(visited[mR[0]][mR[1]][mB[0]][mB[1]] == true) continue;

                // 5. 다음 경우 큐에 넣기
                visited[mR[0]][mR[1]][mB[0]][mB[1]] = true;
                queue.offer(new int[] {mR[0], mR[1], mB[0], mB[1], cur[4] + 1});
            }
        }
        System.out.println(-1);
    }

    static int[] Move(int r, int c, int dir) {
        int cnt = 0;

        while(map[r + dx[dir]][c + dy[dir]] != 'O' && map[r + dx[dir]][c + dy[dir]] != '#') {
            r += dx[dir]; c += dy[dir];
            cnt++;
        }

        return new int[] {r, c, cnt};
    }
}