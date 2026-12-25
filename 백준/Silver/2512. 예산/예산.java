import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        Integer[] numArr = new Integer[tc];
        long sum = 0;
        for(int i = 0; i < tc; i++) {
            numArr[i] = Integer.parseInt(st.nextToken());
            sum += numArr[i];
        }

        Arrays.sort(numArr);
        

        long maxSum = Integer.parseInt(br.readLine());
        if(maxSum >= sum) {
            System.out.println(numArr[tc-1]);
        }

        else {
            int min = 0;
            int max = numArr[tc-1];
            // 이분 탐색(일정 수 이상의 값만)
            while(min <= max) {
                int m = (min + max) / 2;

                long curSum = 0;
                int idx = 0;
                for(int i = 0; i < tc; i++) {
                    if(numArr[i] < m) curSum += numArr[i];
                    else {
                        idx = i;
                        break;
                    }
                }
                curSum += (tc - idx) * m;
                // System.out.println("m: " + m + " / min: " + min + "/ max: " + max + " / curSum: " + curSum);

                if(curSum > maxSum) max = m-1;
                else if(curSum < maxSum) min = m+1;
                else {
                    System.out.println(m);
                    return;
                }
            }
            System.out.println(min-1);
        }
    }
}