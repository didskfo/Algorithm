import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static int move = 0;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        hanoi(n, 1, 2, 3);
        System.out.println(move);
        System.out.println(sb);
    }

    static void hanoi(int cnt, int start, int mid, int end) {
        if (cnt == 1) {
            sb.append(start + " " + end).append("\n");
            move++;
            return;
        }

        hanoi(cnt-1, start, end, mid);
        sb.append(start + " " + end).append("\n");
        move++;
        hanoi(cnt-1, mid, start, end);
    }
}
