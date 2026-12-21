class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff ranges from -999 to +999, shifted by +1000 -> [0, 2000]
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0, s1, s2, memo);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> try all valid contiguous numbers
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> try all valid contiguous numbers
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Neither is a digit; resolve based on wildcard offset (diff)
        boolean res = false;
        if (diff > 0) {
            // s1 has excess wildcards; consume one literal character from s2
            if (j < m) {
                res = dfs(i, j + 1, diff - 1, s1, s2, memo);
            }
        } else if (diff < 0) {
            // s2 has excess wildcards; consume one literal character from s1
            if (i < n) {
                res = dfs(i + 1, j, diff + 1, s1, s2, memo);
            }
        } else {
            // Aligned at literal characters; they must be identical
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0, s1, s2, memo);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
