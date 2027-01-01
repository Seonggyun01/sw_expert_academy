import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        int n = 0;
        for(int i=0;i<3;i++){
            st = new StringTokenizer(br.readLine());
            String str = st.nextToken();
            if(str.equals("FizzBuzz") || str.equals("Fizz") || str.equals("Buzz")) {
                continue;
            }else{
                n = Integer.parseInt(str);
                n = n + (3-i);
                break;
            }
        }
        
        if(n%3==0) {
            if (n % 5 == 0) System.out.println("FizzBuzz");
            else System.out.println("Fizz");
        }
        else {
            if (n % 5 == 0) System.out.println("Buzz");
            else System.out.println(n);
        }
        return;
    }
}
