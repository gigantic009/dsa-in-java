/** LeetCode 1143: returns the length of the longest common subsequence. */
public class LongestCommonSubsequence {
    // Time: O(m * n); auxiliary space: O(m * n).
    public static int length(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Strings must not be null.");
        }

        int m = a.length();
        int n = b.length();
        int[][] dp = new int[m + 1][n + 1];

        // dp[i][j] stores the LCS length for the first i and j characters.
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(length("abcde", "ace")); // 3
    }
}
