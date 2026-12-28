
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        while(true){
            st = new StringTokenizer(br.readLine());
            String n = st.nextToken();

            if(Objects.equals(n, "0")){
                return;
            }
            palindrome(n, 0, n.length()-1);
        }

    }
    private static void palindrome(String str, int l, int r){
        if(l >= r) {
            System.out.println("yes");
            return;
        }
        else if(str.charAt(l) != str.charAt(r)){
            System.out.println("no");
            return;
        }
        else{
            palindrome(str, l+1, r -1);
        }
    }

}
