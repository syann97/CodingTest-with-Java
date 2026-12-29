import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int sum = Integer.parseInt(st.nextToken());
        int diff = Integer.parseInt(st.nextToken());

        if (sum < diff || (sum + diff) % 2 != 0) {
            System.out.println(-1);
        } else {
            int a = (sum + diff) / 2;
            int b = (sum - diff) / 2;
            System.out.println(a + " " + b);
        }
    }
}