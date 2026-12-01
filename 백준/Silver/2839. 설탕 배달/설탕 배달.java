import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int answer = 0;
        if (n % 5 == 0) {
            System.out.println(n/5);
        } else {
            while (n > 0) {
                answer++;
                n -= 3;
                if (n % 5 == 0) {
                    answer += n/5;
                    System.out.println(answer);
                    break;
                }
                if (n < 3) {
                    System.out.println(-1);
                    break;
                }
            }
        }
    }
}
