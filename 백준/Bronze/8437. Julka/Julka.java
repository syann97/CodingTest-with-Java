import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        BigInteger total = new BigInteger(br.readLine().trim());
        BigInteger diff = new BigInteger(br.readLine().trim());

        BigInteger two = BigInteger.valueOf(2);
        BigInteger klaudia = total.add(diff).divide(two);
        BigInteger natalia = total.subtract(diff).divide(two);

        sb.append(klaudia).append('\n').append(natalia);
        System.out.print(sb.toString());
    }
}