import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        List<String> arr = new ArrayList<String>();
        for(int t=0; t<T ;t++){
            st = new StringTokenizer(br.readLine());
            arr.add(new String(st.nextToken()));
        }
        Set<String> set = new HashSet<String>(arr);
        arr = new ArrayList<String>(set);
        arr.sort(null);
        arr.sort(Comparator.comparingInt(String::length));


        StringBuilder answer = new StringBuilder();
        for(int i=0;i<arr.size();i++){
            answer.append(arr.get(i)).append("\n");
        }
        System.out.println(answer);
    }
}
