import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static StringTokenizer st;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] chars = br.readLine().toCharArray();

        StringBuilder strA = new StringBuilder();
        StringBuilder strB = new StringBuilder();

        strA.append(chars[0]);
        int index = 1;
        if (chars[0] == '1' && chars[1] == '0') {
            strA.append(chars[1]);
            index = 2;
        }

        for (int i = index; i < chars.length; i++) {
            strB.append(chars[i]);
        }

        System.out.println(Integer.parseInt(strA.toString()) + Integer.parseInt(strB.toString()));
    }
}
