import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String isbn = st.nextToken();

        int num = 0;
        int index = 0;

        for(int i=0; i<13;i++){
            if(isbn.charAt(i) == 42){
                index = i;
            }
            else{
                if(i%2 == 0){
                    num += (isbn.charAt(i) - '0');
                }
                else{
                    num += (isbn.charAt(i) - '0')*3;
                }
            }
        }

        int answer = 0;

        if(index%2 == 0){
            answer = 10 - (num % 10);
            if(answer == 10){
                answer = 0;
            }
        } else {

            for(int i=0; i< 10; i++){
                if(((num + 3 * i))%10 == 0){
                    answer = i;
                    break;
                }
            }
        }

        System.out.println(answer);

        return;
    }
}
