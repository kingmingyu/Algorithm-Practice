import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 맵의 크기
        int N = Integer.parseInt(br.readLine());
        int[][] map = new int[N][N];

        // 뱀 초기 위치 + 방향
        map[0][0] = 1;
        int x = 0; int y = 0;
        int tailX = 0; int tailY = 0;
        int[] dy = new int[] {1, 0, -1, 0};
        int[] dx = new int[] {0, -1, 0, 1};
        int dir = 0; int tailDir = 0;
        Deque<int[]> queue = new ArrayDeque<>();

        // 사과 입력 받기 (map에서 사과: 2)
        int appleN = Integer.parseInt(br.readLine());
        for(int i = 0; i < appleN; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            map[Integer.parseInt(st.nextToken())-1][Integer.parseInt(st.nextToken())-1] = 2;
        }

        // 뱀 이동 (map에서 뱀: 1)
        int snakeN = Integer.parseInt(br.readLine());
        int answer = 0;
        int curT = 0;
        for(int i = 0; i < snakeN; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            String d = st.nextToken();

            // 다음 방향 전환까지
            for(int j = curT; j < t; j++) {
                // 0. 이동
                x += dx[dir]; y += dy[dir];
                
                // 1. 전진할 곳 확인(맵 밖을 넘어감, 자기 몸이 막고 있음)
                if(x < 0 || y < 0 || x >= N || y >= N || map[x][y] == 1) {
                    System.out.println(answer + 1);
                    return;
                }
                // 2. 사과가 있는 경우(머리만 앞으로 이동)
                if(map[x][y] == 2) {
                    map[x][y] = 1;
                    answer++;
                    continue;
                }
                // 3. 빈 공간인 경우
                answer++;
                // 머리 이동
                map[x][y] = 1;
                // 꼬리 이동
                map[tailX][tailY] = 0;

                // 꼬리 이동 방향 조정
                if(!queue.isEmpty()) {
                    int[] cur = queue.peek();
                    if(cur[0] == tailX && cur[1] == tailY) {
                        queue.poll();
                        tailDir = cur[2];
                    }
                }
                tailX += dx[tailDir]; tailY += dy[tailDir];
            }

            // 방향 전환
            curT = t;
            if(d.equals("D")) {
                dir -= 1;
                if(dir == -1) dir = 3;
            }
            if(d.equals("L")) {
                dir += 1;
                if(dir == 4) dir = 0;
            }
            
            queue.offer(new int[] {x, y, dir});
        }

        // 맵 끝까지 이동시키기
        while(true) {
            // 0. 이동
            x += dx[dir]; y += dy[dir];
            
            // 1. 전진할 곳 확인(맵 밖을 넘어감, 자기 몸이 막고 있음)
            if(x < 0 || y < 0 || x >= N || y >= N || map[x][y] == 1) {
                System.out.println(answer + 1);
                return;
            }
            // 2. 사과가 있는 경우(머리만 앞으로 이동)
            if(map[x][y] == 2) {
                map[x][y] = 1;
                answer++;
                continue;
            }
            // 3. 빈 공간인 경우
            answer++;
            // 머리 이동
            map[x][y] = 1;
            // 꼬리 이동
            map[tailX][tailY] = 0;

            // 꼬리 이동 방향 조정
            if(!queue.isEmpty()) {
                int[] cur = queue.peek();
                if(cur[0] == tailX && cur[1] == tailY) {
                    queue.poll();
                    tailDir = cur[2];
                }
            }
            tailX += dx[tailDir]; tailY += dy[tailDir];
        }
    }
}