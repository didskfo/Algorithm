import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int num1 = a*d + c*b;
        int num2 = b*d;
        int num = gcd(num1, num2);
        System.out.println(num1/num + " " + num2/num);
    }

    static int gcd(int a, int b) {
        int temp;
        while (b!=0) {
            temp = a%b;
            a = b;
            b = temp;
        }
        return a;
    }
}
