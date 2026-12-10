import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Main {
    static StringTokenizer st;
    static ArrayList<Integer>[] graph;
    static int[] dp;
    static int N;
    static int R;
    static int Q;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        Q = Integer.parseInt(st.nextToken());

        dp = new int[N+1];
        graph = new ArrayList[N+1];
        for  (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < N-1; i++) {
            st =  new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph[u].add(v);
            graph[v].add(u);
        }

        makeTreeDp(R, new boolean[N+1]);

        for (int i = 1; i <= Q; i++) {
            int q = Integer.parseInt(br.readLine());
            sb.append(dp[q]).append('\n');
        }

        System.out.print(sb);
    }

    static int makeTreeDp(int u, boolean[] visited) {
        if (visited[u]) {
            return 0;
        }

        visited[u] = true;

        int count = 1;

        for (int v : graph[u]) {
            if (!visited[v]) {
                count += makeTreeDp(v, visited);;
            }
        }

        return dp[u] = count;
    }
}
