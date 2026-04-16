package CP;

import java.io.*;
import java.util.*;
public class BoilerPlate {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);

    public static void main(String[] args) throws IOException {
        int n = readInt(); // Custom method
        pw.println(n);
        pw.close();
    }

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens())
            st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int readInt() throws IOException { return Integer.parseInt(next()); }
}