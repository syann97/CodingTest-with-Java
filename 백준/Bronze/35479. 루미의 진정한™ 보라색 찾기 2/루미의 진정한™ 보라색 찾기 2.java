import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        double rp = Double.parseDouble(st.nextToken()) / 255.0;
        double gp = Double.parseDouble(st.nextToken()) / 255.0;
        double bp = Double.parseDouble(st.nextToken()) / 255.0;

        double K = 1.0 - Math.max(rp, Math.max(gp, bp));

        double C, M, Y;
        if (Math.abs(K - 1.0) < 1e-12) {
            K = 1.0;
            C = 0.0;
            M = 0.0;
            Y = 0.0;
        } else {
            double denom = 1.0 - K;
            C = (1.0 - rp - K) / denom;
            M = (1.0 - gp - K) / denom;
            Y = (1.0 - bp - K) / denom;
        }

        System.out.println(C + " " + M + " " + Y + " " + K);
    }
}