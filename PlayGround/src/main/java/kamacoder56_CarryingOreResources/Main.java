package kamacoder56_CarryingOreResources;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.StringTokenizer;

/**
 * Kamacoder 56 - 携带矿石资源（第八期模拟笔试）(Carrying Ore Resources)
 * https://kamacoder.com/problempage.php?pid=1066
 *
 * A cabin holds at most C units of weight. There are N kinds of ore; ore i has
 * weight w[i], value v[i], and at most k[i] pieces available. Choose how many
 * pieces of each kind to carry so the total weight is within C and the total
 * value is as large as possible. Print that maximum value.
 *
 * Input:
 * Line 1: C N
 * Line 2: N weights w[i]
 * Line 3: N values v[i]
 * Line 4: N available counts k[i]
 * Output: one integer, the maximum total value.
 *
 * Official sample input:
 * 10 3
 * 1 3 4
 * 15 20 30
 * 2 3 2
 *
 * Official sample output:
 * 90
 *
 * Constraints: 1 <= C <= 2000; 1 <= N <= 100; 1 <= w[i], v[i], k[i] <= 1000.
 * Time and memory limits are not shown on the page.
 * The answer is at most C * max(v) = 2,000,000, so int is enough.
 *
 * Implement Main.maxValue.
 * Run Test.main in the IDE for the official sample.
 * Submit this entire file WITHOUT the package declaration. Keep the class name
 * Main, and do not submit Test.java.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        run(System.in, System.out);
    }

    static void run(InputStream input, PrintStream output) throws IOException {
        TokenReader reader = new TokenReader(input);
        String first = reader.next();
        if (first == null) {
            return;
        }

        int capacity = Integer.parseInt(first);
        int n = Integer.parseInt(reader.requireNext());
        int[] weights = readArray(reader, n);
        int[] values = readArray(reader, n);
        int[] counts = readArray(reader, n);

        output.println(maxValue(capacity, weights, values, counts));
    }

    static int maxValue(int capacity, int[] weights, int[] values, int[] counts) {
        int[] dp = new int[capacity + 1];
        for(int i = 0; i < weights.length; i++){
            int count = counts[i];
            while(count > 0){
                for(int j = capacity; j >= weights[i]; j--){
                    dp[j] = Math.max(dp[j], dp[j - weights[i]] + values[i]);
                }
                count--;
            }
        }
        return dp[capacity];
    }

    private static int[] readArray(TokenReader reader, int n) throws IOException {
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = Integer.parseInt(reader.requireNext());
        }
        return array;
    }

    private static class TokenReader {
        private final BufferedReader reader;
        private StringTokenizer tokens = new StringTokenizer("");

        TokenReader(InputStream input) {
            reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        }

        String next() throws IOException {
            while (!tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    return null;
                }
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        String requireNext() throws IOException {
            String token = next();
            if (token == null) {
                throw new EOFException("Incomplete input");
            }
            return token;
        }
    }
}
