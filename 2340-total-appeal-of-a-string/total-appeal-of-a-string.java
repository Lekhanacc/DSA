import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            
            // Substrings starting after lastSeen[ch] up to i, and ending at or after i
            long leftChoices = i - lastSeen[ch];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            lastSeen[ch] = i;
        }

        return totalAppeal;
    }
}
