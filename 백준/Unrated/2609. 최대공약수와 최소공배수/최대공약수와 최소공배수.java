import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int l = Math.max(a, b);
        int s = Math.min(a, b);
        int answer1 = gcd(l,s);
        int answer2 = (l/answer1) * s;
        System.out.println(answer1);
        System.out.println(answer2);

    }
    private static int gcd(int l, int s){
        if(l%s == 0){
            return s;
        }
        else{
            return gcd(s, l%s);
        }
    }
}
