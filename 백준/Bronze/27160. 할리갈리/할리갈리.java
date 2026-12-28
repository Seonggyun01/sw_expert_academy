import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String[] fruits = {"STRAWBERRY", "BANANA", "LIME", "PLUM"};

        int T = Integer.parseInt(st.nextToken());

        Map<String, Integer> map = new HashMap<String, Integer>();
        for(int i=0; i<4;i++) {
            map.put(fruits[i], 0);
        }


        for(int t = 0; t < T ; t ++){
            st = new StringTokenizer(br.readLine());
            String str = st.nextToken();
            int n = Integer.parseInt(st.nextToken());
            if(map.containsKey(str)){
                int pre = map.get(str);
                map.replace(str, pre+n);
            }else {
                map.put(str, n);
            }
        }

        for(int i = 0;i <4 ; i++){
            if(map.get(fruits[i]) == 5){
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }
}
