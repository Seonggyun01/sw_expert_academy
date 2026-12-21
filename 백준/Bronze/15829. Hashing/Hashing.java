import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int len = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        String str = st.nextToken();
        double n = 0;
        for(int i=0;i<len;i++){
            n+= (str.charAt(i) - 'a' + 1) * Math.pow(31,i);
        }
        System.out.println((int) n % 1234567891);

    }
}
