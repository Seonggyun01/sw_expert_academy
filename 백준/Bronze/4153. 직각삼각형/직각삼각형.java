import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        //입력이 0 0 0이면 종료
        ArrayList<Integer> arr = new ArrayList<Integer>();
        arr.add(0, Integer.parseInt(st.nextToken()));
        arr.add(1,Integer.parseInt(st.nextToken()));
        arr.add(2,Integer.parseInt(st.nextToken()));
        arr.sort(null);

        while(!(arr.get(0) == 0 && arr.get(1) == 0 && arr.get(2) == 0)){
            //삼각형이 되는 조건인 경우
            
            if(arr.get(0) + arr.get(1) > arr.get(2)){

                //직각삼각형인 경우
                if((arr.get(0) * arr.get(0)) + (arr.get(1) * arr.get(1)) == (arr.get(2) * arr.get(2))){
                    System.out.println("right");
                }

                //직각삼각형이 아닌 경우
                else{
                    System.out.println("wrong");
                }

            }

            //삼각형이 되지 않는 조건인 경우
            else{
                System.out.println("wrong");
            }
            st = new StringTokenizer(br.readLine());
            arr.set(0, Integer.parseInt(st.nextToken()));
            arr.set(1,Integer.parseInt(st.nextToken()));
            arr.set(2,Integer.parseInt(st.nextToken()));
            arr.sort(null);
        }

        return;

    }
}
