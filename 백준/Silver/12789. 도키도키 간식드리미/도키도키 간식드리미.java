import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Deque<Integer> que = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            que.add(Integer.parseInt(st.nextToken()));
        }

        Stack<Integer> stack = new Stack<>();
        int cur = 1;
        while (!que.isEmpty()) {
            if (que.peekFirst() == cur) {
                que.pollFirst();
                cur++;
            } else {
                stack.add(que.pollFirst());
            }

            while (!stack.isEmpty() && stack.peek() == cur) {
                stack.pop();
                cur++;
            }
        }

        if (stack.isEmpty()) System.out.println("Nice");
        else System.out.println("Sad");
    }
}
