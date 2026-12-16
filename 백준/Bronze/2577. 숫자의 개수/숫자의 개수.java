import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int B = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int C = Integer.parseInt(st.nextToken());

        int num = A * B * C;
        int[] arr = new int[10];

        for(int i=0; i<String.valueOf(num).length();i++){
            arr[String.valueOf(num).charAt(i)-'0']++;
        }

        for(int i=0; i<10;i++){
            System.out.println(arr[i]);
        }
        return;
    }
}
