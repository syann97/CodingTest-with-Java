import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    static int[] dp = new int[10001];
    public static void main(String[] args) throws IOException {
        init();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for  (int i = 0; i < T; i++) {
            int n = Integer.parseInt(br.readLine());

            sb.append(dp[n]).append('\n');
        }

        System.out.println(sb);
    }

    static void init() {
        Arrays.fill(dp, 1);

        for (int num = 2; num <= 3; num++) {
            for (int i = num; i <= 10000; i++) {
                dp[i] += dp[i - num];
            }
        }
    }
}
