import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] pos = new int[n];

        for (int i = 0; i < n; i++) {
            pos[i] = Integer.parseInt(br.readLine());
        }

        int[] dist = new int[n-1];
        for (int i = 0; i < n-1; i++) {
            dist[i] = pos[i+1]-pos[i];
        }

        int g = dist[0];
        for (int i = 1; i < n-1; i++) {
            g = gcd(g, dist[i]);
        }

        System.out.println((pos[n-1]-pos[0])/g + 1 - n);

    }

    static int gcd(int a, int b) {
        int temp;
        while (b != 0) {
            temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}
