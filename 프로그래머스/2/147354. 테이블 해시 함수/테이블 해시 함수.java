import java.util.*;
import java.io.*;

class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        Integer[][] dataS = new Integer[data.length][data[0].length];
        for(int i = 0; i < data.length; i++) {
            for(int j = 0; j < data[0].length; j++) {
                dataS[i][j] = data[i][j];
            }
        }
        
        Arrays.sort(dataS, (o1, o2) -> {
            if(o1[col-1].equals(o2[col-1])) return o2[0] - o1[0];
            return o1[col-1] - o2[col-1];
        });
        
        int answer = 0;
        for(int i = row_begin - 1; i <= row_end-1; i++) {
            Integer[] cur = dataS[i];
            int curAnswer = 0;
            for(int j = 0; j < cur.length; j++) {
                curAnswer += cur[j] % (i + 1);
            }
            //xor연산
            answer ^= curAnswer;
        }
        
        return answer;
    }
}