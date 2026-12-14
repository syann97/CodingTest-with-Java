import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static StringTokenizer st;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s1 = br.readLine();
        String s2 = br.readLine();

        int R = s1.length();
        int C = s2.length();

        int[][] dp = new int[R+1][C+1];
        int max = 0;

        for (int i = 1; i <= R; i++) {
            for (int j = 1; j <= C; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                    if (dp[i][j] > max) {
                        max = dp[i][j];
                    }
                }
                else {
                    dp[i][j] = 0;
                }
            }
        }

        System.out.println(max);
    }
}
