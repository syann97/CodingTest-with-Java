import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static StringTokenizer st;
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());

        int Y = 0;
        int M = 0;

        for (int i = 0; i < N; i++) {
            int t = Integer.parseInt(st.nextToken()) + 1;

            Y += (t % 30 == 0 ? t / 30 : (t / 30) + 1) * 10;
            M += (t % 60 == 0 ? t / 60 : (t / 60) + 1) * 15;
        }

        if (M < Y) {
            System.out.println("M " + M);
        }
        else if (Y == M) {
            System.out.println("Y M " + Y);
        }
        else {
            System.out.println("Y " + Y);
        }
    }
}
