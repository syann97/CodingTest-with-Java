import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
    static class Node {
        int y;
        int x;

        public Node (int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    static StringTokenizer st;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, -1, 0, 1};
    static int R;
    static int C;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        char[][] area = new char[R][C];

        for (int i = 0; i < R; i++) {
            area[i] = br.readLine().toCharArray();
        }

        int answer = 0;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (area[i][j] == 'L') {
                    answer = Math.max(answer, bfs(i, j, area));
                }
            }
        }

        System.out.println(answer);
    }

    static int bfs(int sy, int sx, char[][] area) {
        boolean[][] visited = new boolean[R][C];
        visited[sy][sx] = true;

        ArrayDeque<Node> q = new ArrayDeque<>();
        q.offer(new Node(sy, sx));

        int t = 0;

        while (true) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Node node = q.poll();

                for (int d = 0; d < 4; d++) {
                    int ny = node.y + dy[d];
                    int nx = node.x + dx[d];

                    if (ny < 0 || ny >= R || nx < 0 || nx >= C || visited[ny][nx] || area[ny][nx] != 'L') continue;

                    visited[ny][nx] = true;
                    q.offer(new Node(ny, nx));
                }
            }

            if (q.isEmpty()) return t;

            t++;
        }
    }
}
