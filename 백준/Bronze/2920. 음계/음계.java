import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int pre = Integer.parseInt(st.nextToken());

        int answer = 0;

        for(int i=1; i<8; i++){
            int next = Integer.parseInt(st.nextToken());
            if(Math.abs(pre - next) == 1){
                pre = next;
                answer = 1;
            }
            else{
                answer = 0;
                break;
            }

        }
        if(answer == 1){
            if(pre == 1){
                answer = -1;
            }
        }

        if(answer == 1){
            System.out.println("ascending");
        } else if (answer == -1){
            System.out.println("descending");
        } else {
            System.out.println("mixed");
        }
    }
}
