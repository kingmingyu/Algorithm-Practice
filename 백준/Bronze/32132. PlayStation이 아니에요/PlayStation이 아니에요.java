import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        StringBuilder str = new StringBuilder(br.readLine());
        for(int i = 0; i < str.length(); i++) {
            while(i+2 < str.length() 
                  && (str.charAt(i) == 'P' && str.charAt(i+1) == 'S'
                  && (str.charAt(i+2) == '4' || str.charAt(i+2) == '5'))) {
                str.deleteCharAt(i+2);
            }
        }

        System.out.println(str);
    }
}