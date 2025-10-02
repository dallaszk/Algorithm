package dynamicProgramming.twoD;

public class MinDistance {
    public int minDistance(String word1, String word2) {
        return func(word1, word2, 1, 1, 1);

    }

    private int func(String word1, String word2, int a, int b, int c) {
        char[] str1 = word1.toCharArray();
        char[] str2 = word2.toCharArray();
        int m = str1.length, n = str2.length;

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i * b;
        }

        for (int j = 0; j <= n; j++) {
            dp[0][j] = j * a;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                int p1 = Integer.MAX_VALUE;
                if (str1[i - 1] == str2[j - 1]) { //相等，没有代价
                    p1 = dp[i - 1][j - 1];
                }
                int p2 = Integer.MAX_VALUE;
                if (str1[i - 1] != str2[j - 1]) { //不相等,替换的代价
                    p2 = dp[i - 1][j - 1] + c;
                }

                int p3 = dp[i][j - 1] + a; //插入，列方向
                int p4 = dp[i - 1][j] + b; //删除，行方向

                dp[i][j] = Math.min(Math.min(p1, p2), Math.min(p3, p4));

            }
        }

        return dp[m][n];
    }
}
