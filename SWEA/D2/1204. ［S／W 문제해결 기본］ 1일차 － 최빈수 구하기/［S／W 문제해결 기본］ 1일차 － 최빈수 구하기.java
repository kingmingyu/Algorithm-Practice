import java.util.*;
import java.io.*;

class Solution{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());
        
        for(int i = 1; i <= tc; i++) {
            br.readLine();
            HashMap<Integer, Integer> map = new HashMap<>();
            String numStr = br.readLine();
            String[] numArr = numStr.split(" ");
            
            for(int j = 0; j < numArr.length; j++) {
                int cur = Integer.parseInt(numArr[j]);
                map.put(cur, map.getOrDefault(cur, 0) + 1);
            }
            
            int max = 0;
            int answer = 0;
            for(int k : map.keySet()) {
                if(max <= map.get(k)) {
                    max = map.get(k);
                    answer = Math.max(k, answer);
                }
            }
            
            System.out.println("#" + i + " " + answer);
        }
    }
}