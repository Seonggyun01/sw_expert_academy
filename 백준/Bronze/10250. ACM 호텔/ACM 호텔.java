import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb;

        int T = Integer.parseInt(st.nextToken());
        for(int t = 0 ; t < T ; t++){
            st = new StringTokenizer(br.readLine());
            int H = Integer.parseInt(st.nextToken());
            int W = Integer.parseInt(st.nextToken());
            int N = Integer.parseInt(st.nextToken());

            int h = N % H;
            int w = N / H;
            if(N % H > 0){
                w++;
            }

            if(h == 0){
                h = H;
            }
            

            sb = new StringBuilder();
            sb.append(h);
            if(w<10){
                sb.append(0);
            }
            sb.append(w);

            System.out.println(sb);
        }
        return;
    }
    
}
