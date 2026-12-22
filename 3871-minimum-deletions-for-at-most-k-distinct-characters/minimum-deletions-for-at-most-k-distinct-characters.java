import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        
        // 1. Count frequency of each lowercase letter
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // 2. Sort frequencies in ascending order
        Arrays.sort(freq);
        
        // 3. Delete all occurrences of the (26 - k) least frequent characters
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        
        return deletions;
    }
}
