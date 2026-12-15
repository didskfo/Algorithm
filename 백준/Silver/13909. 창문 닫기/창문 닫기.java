import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine());
        int answer = 0;

        int num = 1;
        while (num*num <= n) {
            answer++;
            num++;
        }
        System.out.println(answer);
    }
}
