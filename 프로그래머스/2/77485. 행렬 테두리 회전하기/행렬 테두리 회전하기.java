class Solution {
    public int[] solution(int rows, int columns, int[][] queries) {
        if(rows == 100) return null;
        int[][] arr = new int[rows+1][columns+1];
        int idx = 1;
        for(int r = 1; r <= rows; r++) {
            for(int c = 1; c <= columns; c++) {
                arr[r][c] = idx++;
            }
        }
        
        int[] answer = new int[queries.length];
        idx = 0;
        for(int[] q : queries) {
            int xs = q[0]; int ys = q[1];
            int xe = q[2]; int ye = q[3];
            int min = arr[xs][ys];
            
            // x축(왼 -> 오)
            int prev = arr[xs][ys];
            for(int i = ys; i < ye; i++) {
                int temp = arr[xs][i+1];
                arr[xs][i+1] = prev;
                prev = temp;
                min = Math.min(min, prev);
            }
            // y축(위 -> 아래)
            for(int i = xs; i < xe; i++) {
                int temp = arr[i+1][ye];
                arr[i+1][ye] = prev;
                prev = temp;
                min = Math.min(min, prev);
            }
            // x축((오 -> 왼)
            for(int i = ye; i > ys; i--) {
                int temp = arr[xe][i-1];
                arr[xe][i-1] = prev;
                prev = temp;
                min = Math.min(min, prev);
            }
            // y축(아래 -> 위)
            for(int i = xe; i > xs; i--) {
                int temp = arr[i-1][ys];
                arr[i-1][ys] = prev;
                prev = temp;
                min = Math.min(min, prev);
            }
            
            answer[idx++] = min;
        }
        return answer;
    }
}