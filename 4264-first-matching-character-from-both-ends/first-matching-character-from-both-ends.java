class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        // Check characters from both ends moving towards the center
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        
        return -1;
    }
}
