import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int t = 0 ; t < T ; t++){
            st = new StringTokenizer(br.readLine());
            String answer = st.nextToken();
            int len = answer.length();
            int score = 1;
            int sum = 0;
            for(int j=0;j<len;j++){
                if(answer.charAt(j) == 'O'){
                    sum+=score;
                    score++;
                }else{
                    score = 1;
                }
            }
            System.out.println(sum);
        }
    }
}
