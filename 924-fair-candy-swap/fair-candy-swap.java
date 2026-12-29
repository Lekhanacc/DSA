import java.util.HashSet;
import java.util.Set;

class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        for (int a : aliceSizes) {
            sumA += a;
        }

        int sumB = 0;
        Set<Integer> bobSet = new HashSet<>();
        for (int b : bobSizes) {
            sumB += b;
            bobSet.add(b);
        }

        // Alice gives 'a' and receives 'b':
        // sumA - a + b = sumB - b + a  =>  b = a + (sumB - sumA) / 2
        int delta = (sumB - sumA) / 2;

        for (int a : aliceSizes) {
            int targetB = a + delta;
            if (bobSet.contains(targetB)) {
                return new int[]{a, targetB};
            }
        }

        return new int[0];
    }
}
