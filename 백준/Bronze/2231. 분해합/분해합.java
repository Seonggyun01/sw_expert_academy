import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        String input = st.nextToken();
        int len = input.length();
        int N = Integer.parseInt(input);
        int answer = 0;

        for(int  i= (int) Math.pow(10,len-2); i<N;i++){
            String num = String.valueOf(i);
            int temp = 0;
            for(int j=0;j<String.valueOf(i).length();j++){
                temp += num.charAt(j)-'0';
            }
            if(N == i+temp){
                answer = i;
                break;
            }

        }

        System.out.println(answer);
        return;
    }
}
