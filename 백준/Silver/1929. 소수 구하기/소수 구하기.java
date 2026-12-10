import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();
        for (int i = m; i <= n; i++) {
            if (isPrime(i)) sb.append(i).append("\n");
        }
        System.out.println(sb);
    }

    static boolean isPrime(int a) {
        if (a == 0 || a == 1) return false;
        for (int i = 2; i*i <= a; i++) {
            if (a % i == 0) return false;
        }
        return true;
    }
}
