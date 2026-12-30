import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long N = Long.parseLong(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();
        boolean found = false;

        for (int k = L; k <= 100; k++) {
            long sum = (long) k * (k - 1) / 2;
            long remain = N - sum;

            if (remain < 0) {
                break;
            }

            if (remain % k == 0) {
                long x = remain / k;
                for (int i = 0; i < k; i++) {
                    sb.append(x + i).append(' ');
                }
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(sb.toString().trim());
        } else {
            System.out.println(-1);
        }
    }
}