import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            long n = Long.parseLong(br.readLine());
            while (true) {
                if (isPrime(n)) break;
                n++;
            }
            sb.append(n).append("\n");
        }
        System.out.println(sb);
    }

    static boolean isPrime(long a) {
        if (a == 0 || a == 1) return false;
        for (long i = 2; i*i <= a; i++) {
            if (a % i == 0) return false;
        }
        return true;
    }
}
