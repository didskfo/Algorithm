import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Deque<String> que = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String[] input = br.readLine().split(" ");
            String str = input[0];
            if (str.equals("push")) que.add(input[1]);
            else if (str.equals("pop")) sb.append(que.isEmpty() ? -1 : que.pollFirst()).append("\n");
            else if (str.equals("size")) sb.append(que.size()).append("\n");
            else if (str.equals("empty")) sb.append(que.isEmpty() ? 1 : 0).append("\n");
            else if (str.equals("front")) sb.append(que.isEmpty() ? -1 : que.peekFirst()).append("\n");
            else sb.append(que.isEmpty() ? -1 : que.peekLast()).append("\n");
        }

        System.out.println(sb);
    }
}
