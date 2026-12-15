import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean[] check = new boolean[1000001];
        Arrays.fill(check, true);
        check[0] = false;
        check[1] = false;
        for (int i = 2; i*i < 1000001; i++) {
            if (check[i]) {
                for (int j = i*2; j < 1000001; j+=i) {
                    check[j] = false;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int cnt = 0;
            for (int i = 1; i <= n/2; i++) {
                int num1 = i;
                int num2 = n-i;
                if (check[num1] && check[num2]) {
                    cnt++;
                }
            }
            sb.append(cnt).append("\n");
        }

        System.out.println(sb);
    }
}
