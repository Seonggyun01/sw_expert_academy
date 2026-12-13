import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        //집합이 0이면 최종 결과도 0이어야 함. 무조건 N을 만들 수 있음.
        if(M == 0){
            System.out.println(0);
            return;
        }
        boolean[] arr = new boolean[1002];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<M; i++){
            arr[Integer.parseInt(st.nextToken())] = true;
        }

        //자연수 N은 정해짐. 해당 집합에 속하지 않은 자연수 3개를 구해서 곱하고 N을 뺐을때 0에 가장 가까운 수를 찾자.
        //서로 다른 자연수가 아니라, 중복 가능,

        int min = Integer.MAX_VALUE;
        for(int i = 1; i<= 1001;i++){
            if(arr[i]){
                continue;
            }
            for(int j=i; j<=1001 ; j++){
                if(arr[j]){
                    continue;
                }
                for(int k=j; k<=1001; k++){
                    if(arr[k]){
                        continue;
                    }
                    int n = i*j*k;
                    if(min > Math.abs(N - n)){
                        min = Math.abs(N - n);
                    }
                }
            }
        }
        System.out.println(min);

    }
}
