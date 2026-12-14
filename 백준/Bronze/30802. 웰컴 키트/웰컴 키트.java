import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] size = new int[6];

        for(int i = 0; i < 6; i++ ){
            size[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());

        //Tcount 구하기
        int Tcount = 0;
        for(int i=0; i<6; i++){
            Tcount += size[i] / T;
            if(size[i] % T > 0){
                Tcount++;
            }
        }

        //P 묶음 구하기
        int P1 = N / P;
        //P 나머지 구하기
        int P2 = N % P;

        System.out.println(Tcount);
        System.out.println(P1 + " " + P2);


        //티셔츠는 남아도 되자만 부족해서는 안됨.
        //신청한 사이즈대로 나눠줘야 함.
        //펜은 남거나 부족해서는 안된고 정확히 참가자 수만큼 준비되어 있음.
        //티셔츠는 같은 사이즈의 T장 묶음으로 주문 가능? => 각 사이즈 별로 최소 묶음 수 그냥 나눗셈하고 나머지 여부 체크
        // 펜은 몫과 나머지


    }
}
