import java.util.Scanner;

public class LCS {

    // Function to find LCS
    static String findLCS(String X, String Y) {
        int m = X.length();
        int n = Y.length();

        int dp[][] = new int[m + 1][n + 1];

        // Step 1: Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Step 2: Backtrack to find LCS string
        int i = m, j = n;
        String lcs = "";

        while (i > 0 && j > 0) {
            if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                lcs = X.charAt(i - 1) + lcs;
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return lcs;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter first string: ");
        String X = sc.nextLine();

        System.out.print("Enter second string: ");
        String Y = sc.nextLine();

        // Find LCS
        String lcs = findLCS(X, Y);

        // Output
        System.out.println("\nLongest Common Subsequence: " + lcs);
        System.out.println("Length of LCS: " + lcs.length());

        sc.close();
    }
}
