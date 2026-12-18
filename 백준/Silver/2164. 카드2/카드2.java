import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Deque<Integer> que = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            que.add(i);
        }

        while (que.size() > 1) {
            que.pollFirst();
            que.add(que.pollFirst());
        }

        System.out.println(que.poll());
    }
}
