import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input;
        StringBuilder sb = new StringBuilder();
        while ((input = br.readLine()) != null) {
            int n = Integer.parseInt(input);
            int len = (int)Math.pow(3, n);
            char[] arr = new char[len];
            Arrays.fill(arr, '-');

            cantor(arr, 0, len);
            sb.append(arr).append("\n");
        }
        System.out.println(sb);
    }

    static void cantor(char[] arr, int start, int len) {
        if (len == 1) return;

        int size = len/3;
        for (int i = start+size; i < start+size*2; i++) {
            arr[i] = ' ';
        }

        cantor(arr, start, size);
        cantor(arr, start+size*2, size);
    }
}
