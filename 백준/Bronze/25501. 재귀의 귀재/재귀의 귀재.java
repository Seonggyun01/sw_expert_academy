import java.io.*;
import java.util.*;

public class Main {
    static int count = 0;

    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int t = 0; t < T ; t++){
            st = new StringTokenizer(br.readLine());
            count = 0;
            int result = isPalindrome(st.nextToken());
            System.out.println(result+" "+count);
        }
    }

    private static int recurtion(String s, int l, int r){
        count++;
        if(l >= r) return 1;
        else if(s.charAt(l) != s.charAt(r)) return 0;
        else return recurtion(s, l+1, r-1);
    }

    private static int isPalindrome(String s){
        return recurtion(s, 0, s.length()-1);
    }
}
