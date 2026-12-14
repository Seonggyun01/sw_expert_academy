import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int T = Integer.parseInt(st.nextToken());
        for(int t = 0; t < T ; t ++){
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int r1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int r2 = Integer.parseInt(st.nextToken());

            // 두 원의 중심 거리 구하기
            double distance = Math.sqrt((x1-x2)*(x1-x2) + (y1-y2)*(y1-y2));
            
            // 두 원이 안 만나는 경우
            if(distance > r1 + r2 || distance < Math.abs(r1 - r2)){
                System.out.println(0);
            }
            
            // 두 원이 같을 경우 무한대
            else if(x1 == x2 && y1 == y2 && r1 == r2){
                System.out.println(-1);
            }

            // 두 원의 거리가 반지름 합이랑 같은 경우
            else if(distance == r1 + r2 || distance == Math.abs(r1 - r2)){
                System.out.println(1);
            }

            // 두 원이 2점에서 만나는 경우
            else if(distance < r1 + r2 || distance > Math.abs(r1-r2)){
                System.out.println(2);
            }

            

        }
    }
}
