import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int len = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        String str = st.nextToken();
        BigInteger n = BigInteger.valueOf(0);
        BigInteger m = BigInteger.valueOf(1);
        for(int i=0;i<len;i++){
            n = n.add(BigInteger.valueOf(str.charAt(i) - 'a' + 1).multiply(m));
            m = m.multiply(BigInteger.valueOf(31));
        }
        System.out.println(n.mod(BigInteger.valueOf(1234567891)) );

    }
}
