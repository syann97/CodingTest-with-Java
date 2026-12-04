import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;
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
    static char[][] board;
    static int R;
    static int C;

    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        board = new char[R][C];

        ArrayDeque<Node> hq = new ArrayDeque<>();
        ArrayDeque<Node> wq = new ArrayDeque<>();

        for (int i = 0; i < R; i++) {
            board[i] = br.readLine().toCharArray();
            for (int j = 0; j < C; j++) {
                if (board[i][j] == 'S') {
                    hq.offer(new Node(i, j));
                }
                else if (board[i][j] == '*') {
                    wq.offer(new Node(i, j));
                }
            }
        }

        sb.append(bfs(hq, wq)).append("\n");

        System.out.print(sb);
    }

    static String bfs(Deque<Node> hq, Deque<Node> wq) {
        int time = 0;

        while (true) {
            int wSize = wq.size();

            while (wSize-- > 0) {
                Node water = wq.poll();

                for (int d = 0; d < 4; d++) {
                    int ny = water.y + dy[d];
                    int nx = water.x + dx[d];

                    if (ny < 0 || ny >= R || nx < 0 || nx >= C) continue;
                    if (board[ny][nx] == 'X' || board[ny][nx] == 'D' || board[ny][nx] == '*') continue;

                    board[ny][nx] = '*';
                    wq.offer(new Node(ny, nx));
                }
            }

            int hSize = hq.size();

            while (hSize-- > 0) {
                Node hedgehog = hq.poll();

                for (int d = 0; d < 4; d++) {
                    int ny = hedgehog.y + dy[d];
                    int nx = hedgehog.x + dx[d];

                    if (ny < 0 || ny >= R || nx < 0 || nx >= C) continue;
                    if (board[ny][nx] == 'D') return Integer.toString(time + 1);
                    if (board[ny][nx] != '.') continue;

                    board[ny][nx] = 'S';
                    hq.offer(new Node(ny, nx));
                }
            }

            if (hq.isEmpty()) return "KAKTUS";
            time++;
        }
    }
}
