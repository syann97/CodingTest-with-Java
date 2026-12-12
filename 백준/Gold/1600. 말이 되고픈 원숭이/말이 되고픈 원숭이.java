import java.io.*;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static class Node {
        int z;
        int y;
        int x;


        public Node (int z, int y, int x) {
            this.z = z;
            this.y = y;
            this.x = x;
        }
    }

    static StringTokenizer st;
    static boolean[][] isObstacle;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, -1, 0, 1};
    static int[] hdy = {-2, -2, -1, -1, 1, 1, 2, 2};
    static int[] hdx = {-1, 1, -2, 2, -2, 2, -1, 1};
    static int K;
    static int R;
    static int C;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        K = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());
        C = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());


        isObstacle = new boolean[R][C];
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                isObstacle[i][j] = Integer.parseInt(st.nextToken()) == 1;
            }
        }

        System.out.println(bfs());
    }

    static int bfs() {
        if (R == 1 && C == 1) return 0;

        ArrayDeque<Node> q = new ArrayDeque<>();
        q.offer(new Node(0, 0, 0));

        boolean[][][] visited = new boolean[K+1][R][C];
        visited[0][0][0] = true;

        int time = 0;
        while(true) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Node node = q.poll();
                int z = node.z;
                int y = node.y;
                int x = node.x;

                for (int d = 0; d < 4; d++) {
                    int ny = node.y + dy[d];
                    int nx = node.x + dx[d];

                    if (ny == R-1 && nx == C-1) return time + 1;

                    if (!isValid(z, ny, nx, visited)) continue;

                    q.offer(new Node(z, ny, nx));
                    visited[z][ny][nx] = true;

                }

                if (z < K) {
                    for (int d = 0; d < 8; d++) {
                        int nz = z + 1;
                        int ny = y + hdy[d];
                        int nx = x + hdx[d];

                        if (ny == R-1 && nx == C-1) return time + 1;

                        if (!isValid(nz, ny, nx, visited)) continue;

                        q.offer(new Node (nz, ny, nx));
                        visited[nz][ny][nx] = true;
                    }
                }
            }

            if (q.isEmpty()) return -1;

            time++;
        }
    }

    static boolean isValid (int z, int y, int x, boolean[][][] visited) {
        return 0 <= y && y < R && 0 <= x && x < C && !visited[z][y][x] && !isObstacle[y][x];
    }
}