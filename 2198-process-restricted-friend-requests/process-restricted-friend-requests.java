class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(parent, requests[i][0]);
            int rootV = find(parent, requests[i][1]);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;
            for (int[] res : restrictions) {
                int rootX = find(parent, res[0]);
                int rootY = find(parent, res[1]);

                // Check if merging rootU and rootV connects restricted pair (rootX, rootY)
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]); // Path compression
        }
        return parent[x];
    }
}
