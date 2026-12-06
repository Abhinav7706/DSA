
import java.util.*;

class Solution {
    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build directed graph
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Perform Hierholzer's DFS
        dfs(start);

        // Step 4: Reverse result
        Collections.reverse(result);

        // Step 5: Convert to array
        int[][] ans = new int[result.size()][2];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private void dfs(int node) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pollFirst();

            dfs(next);
            
            result.add(new int[]{node, next});
        }
    }
}

