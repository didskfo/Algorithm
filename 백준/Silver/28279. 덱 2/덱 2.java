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
            String num = input[0];
            if (num.equals("1")) que.addFirst(input[1]);
            else if (num.equals("2")) que.add(input[1]);
            else if (num.equals("3")) sb.append(que.isEmpty() ? -1 : que.pollFirst()).append("\n");
            else if (num.equals("4")) sb.append(que.isEmpty() ? -1 : que.pollLast()).append("\n");
            else if (num.equals("5")) sb.append(que.size()).append("\n");
            else if (num.equals("6")) sb.append(que.isEmpty() ? 1 : 0).append("\n");
            else if (num.equals("7")) sb.append(que.isEmpty() ? -1 : que.peekFirst()).append("\n");
            else if (num.equals("8")) sb.append(que.isEmpty() ? -1 : que.peekLast()).append("\n");
        }

        System.out.println(sb);
    }
}
