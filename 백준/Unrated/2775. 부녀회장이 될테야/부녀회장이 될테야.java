import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int t = 0 ; t < T ; t ++ ){
            st = new StringTokenizer(br.readLine());
            int k = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            int[][] arr = new int[k+1][n];

            for(int i = 0 ; i < k + 1 ;i++){
                if (i == 0) {
                    for(int j = 0 ; j < n ; j ++){
                        arr[i][j] = j + 1;
                    }
                }
                else{
                    for(int j = 0 ; j < n ; j++){
                        if(j==0){
                            arr[i][j] = arr[i-1][j];
                        }
                        else{
                            arr[i][j] = arr[i-1][j] + arr[i][j-1];
                        }
                    }
                }
            }
            System.out.println(arr[k][n-1]);

        }
    }
}