import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String a = br.readLine().trim();
        String b = br.readLine().trim();

        int lenA = a.length();
        int lenB = b.length();
        int answer = lenA + lenB;

        for (int offset = -lenB; offset <= lenA; offset++) {
            boolean possible = true;

            for (int i = 0; i < lenB; i++) {
                int posA = i + offset;

                if (posA >= 0 && posA < lenA) {
                    if (a.charAt(posA) == '2' && b.charAt(i) == '2') {
                        possible = false;
                        break;
                    }
                }
            }

            if (possible) {
                int l = Math.min(0, offset);
                int r = Math.max(lenA, offset + lenB);
                answer = Math.min(answer, r - l);
            }
        }

        System.out.println(answer);
    }
}