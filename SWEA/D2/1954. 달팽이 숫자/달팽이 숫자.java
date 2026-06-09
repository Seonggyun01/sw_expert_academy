import java.util.Scanner;
import java.util.Arrays;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    static int[] dr ={0,1,0,-1};
    static int[] dc ={1,0,-1,0};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        for(int t = 1; t <= T; t++){
            int N = Integer.parseInt(br.readLine());
            int[][] arr = new int[N][N];
            
            int r = 0;
            int c = 0;
            int d = 0;
            for(int i=1;i<=N*N;i++){
                
                arr[r][c] = i;
                int nr = r + dr[d];
                int nc = c + dc[d];
                if(nr >= N || nr < 0 || nc >= N || nc < 0 || arr[nr][nc] != 0){
                    d = (d+1) % 4;
                }
                r+=dr[d];
                c+=dc[d];
            }

            System.out.println("#"+t);
            for(int i=0; i< N; i++){
                for(int j=0; j<N; j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
