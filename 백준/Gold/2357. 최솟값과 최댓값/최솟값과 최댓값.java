import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static class Status {
        int min;
        int max;

        public  Status(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    static final Status no = new Status(Integer.MAX_VALUE, Integer.MIN_VALUE);
    static StringTokenizer st;
    static Status[] tree;
    static int N;
    static int M;
    static int L;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        L = 1;

        while (L < N) {
            L <<= 1;
        }

        tree = new Status[L<<1];

        for (int i = L; i < L+N; i++) {
            int n = Integer.parseInt(br.readLine());
            tree[i] = new Status(n, n);
        }

        for (int i = L-1; i >= 1; i--) {
            Status l = tree[i<<1] == null ? no : tree[i<<1];
            Status r = tree[(i<<1)|1] == null ? no :  tree[(i<<1)|1];

            tree[i] = new Status(Math.min(l.min, r.min), Math.max(l.max, r.max));
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());

            Status r = search(1, 1, L, s, e);
            sb.append(r.min).append(" ").append(r.max).append("\n");
        }

        System.out.println(sb);
    }

    static Status search(int i, int s, int e, int l, int r) {
        if (r < s || l > e) {
            return no;
        }

        if (l <= s && e <= r) {
            return tree[i];
        }

        int m = s + (e - s) / 2;
        Status left = search(i<<1, s, m, l, r);
        Status right = search((i<<1)|1, m+1, e, l, r);

        return new Status(Math.min(left.min, right.min), Math.max(left.max, right.max));
    }
}
