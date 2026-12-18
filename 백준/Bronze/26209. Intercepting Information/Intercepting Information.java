import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static StringTokenizer st;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());

        System.out.println(getAnswer(st));
    }

    static String getAnswer(StringTokenizer st) {
        while (st.hasMoreTokens()) {
            if (st.nextToken().equals("9")) {
                return "F";
            }
        }

        return "S";
    }
}
