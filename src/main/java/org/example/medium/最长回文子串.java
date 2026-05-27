package org.example.medium;

public class 最长回文子串 {
    public String longestPalindrome(String s) {
        if (s.length() < 2) return s;
        boolean[][] dp = new boolean[s.length()][s.length()];
        for (int i = 0; i < s.length(); i++) {
            dp[i][i] = true;
        }
        int begin = 0;
        int maxLength = 1;
        for(int L = 2; L <= s.length(); L++) {
            for (int i = 0; i + L - 1 < s.length(); i++) {
                int j = i + L - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = false;
                } else {
                    if (L <= 3) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                    if (dp[i][j] && L > maxLength) {
                        maxLength = L;
                        begin = i;
                    }
                }
            }
        }
        return s.substring(begin, begin + maxLength);
    }
}
