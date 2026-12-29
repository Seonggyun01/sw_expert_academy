import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[][] arr = new int[N+1][K+1];
        System.out.println(binoMemo(N, K, arr));
    }
    private static int binoMemo(int n, int k, int[][] dp){
        if(k == 0 || k == n) return 1;
        if(dp[n][k] != 0) return dp[n][k];
        return dp[n][k] = binoMemo(n-1, k-1, dp) + binoMemo(n-1, k,dp);
    }
}


/*
1
1 1
1 2 1
1 3 3 1
 */
