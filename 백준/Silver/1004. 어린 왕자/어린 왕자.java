import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            int n = Integer.parseInt(br.readLine());
            int count = 0;

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                int cx = Integer.parseInt(st.nextToken());
                int cy = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());

                int rSq = r * r;
                int d1Sq = (x1 - cx) * (x1 - cx) + (y1 - cy) * (y1 - cy);
                int d2Sq = (x2 - cx) * (x2 - cx) + (y2 - cy) * (y2 - cy);

                boolean startInside = d1Sq < rSq;
                boolean endInside = d2Sq < rSq;

                if (startInside != endInside) {
                    count++;
                }
            }
            sb.append(count).append('\n');
        }

        System.out.print(sb);
    }
}