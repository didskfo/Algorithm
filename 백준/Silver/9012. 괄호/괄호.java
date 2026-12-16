import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            char[] arr = br.readLine().toCharArray();
            int cnt = 0;
            boolean check = true;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == '(') cnt++;
                else {
                    if (cnt > 0) cnt--;
                    else check = false;
                }
            }

            if (check && cnt == 0) sb.append("YES").append("\n");
            else sb.append("NO").append("\n");
        }

        System.out.println(sb);
    }
}
