class Solution {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            // Already friends
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int px = find(parent, restriction[0]);
                int py = find(parent, restriction[1]);

                // Check whether merging pu and pv violates restriction
                if ((pu == px && pv == py) ||
                    (pu == py && pv == px)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(parent, size, pu, pv);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    // Union by size
    private void union(int[] parent, int[] size, int a, int b) {

        if (size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];
    }
}
