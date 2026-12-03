
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                          List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Add group dependency only if groups differ
                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 5: Topological sort of groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Group items according to sorted group order
        List<Integer>[] groupedItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupedItems[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groupedItems[group[item]].add(item);
        }

        // Step 7: Construct final answer
        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Kahn's BFS Topological Sort
    private List<Integer> topologicalSort(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
