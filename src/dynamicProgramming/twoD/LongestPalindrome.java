package dynamicProgramming.twoD;

public class LongestPalindrome {
    public String longestPalindrome(String s) {
        int len = s.length();
        int maxLen = 1;
        int begin = 0;
        boolean[][] dp = new boolean[len][len];
        char[] charArray = s.toCharArray();

        for (int j = 0; j < len; j++) {
            char c1 = charArray[j]; // 右边界
            for (int i = 0; i < j; i++) {
                char c2 = charArray[i]; // 左边界
                if (c1 == c2) {
                    if (j - i <= 2)
                        dp[i][j] = true; // 长度为2或3的子串，只要两端字符相等就是回文
                    else if (dp[i + 1][j - 1]) { // 长度大于3的子串，依赖于去掉两端字符后的子串是否为回文
                        dp[i][j] = dp[i + 1][j - 1];
                    }

                    if (dp[i][j] && j - i + 1 > maxLen) { // 更新最大长度和起始位置
                        maxLen = j - i + 1;
                        begin = i;
                    }
                }
            }

        }

        return s.substring(begin, begin + maxLen);
    }

}
