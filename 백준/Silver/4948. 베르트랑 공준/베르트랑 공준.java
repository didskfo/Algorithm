import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        List<Integer> prime = new ArrayList<>();
        for (int i = 2; i <= 256912; i++) {
            if (isPrime(i)) prime.add(i);
        }

        while (true) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) break;

            int cnt = 0;

            for (int i = 0; i < prime.size(); i++) {
                int a = prime.get(i);
                if (a > n && a <= 2*n) {
                    cnt++;
                }
            }

            sb.append(cnt).append("\n");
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
