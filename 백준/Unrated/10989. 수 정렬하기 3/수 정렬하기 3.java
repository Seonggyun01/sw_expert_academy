import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int[] arr = new int[10001];


        for(int i = 0 ; i < N ; i++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            arr[n]++;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < 10001 ; i ++){
            if(arr[i] == 0){
                continue;
            }
            else{
                for(int j=0;j<arr[i];j++){
                    sb.append(i).append("\n");
                }
            }
        }
        System.out.println(sb);
    }
}
