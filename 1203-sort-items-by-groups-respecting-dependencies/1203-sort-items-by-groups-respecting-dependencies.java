
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Give a separate group ID to items having group = -1
        // Each such item gets its own individual group.
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create graphs for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Store incoming edge counts
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // If both items belong to different groups
                if (group[prev] != group[i]) {

                    // Add dependency between groups
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;

                } else {

                    // Add dependency between items
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                }
            }
        }

        // Step 4: Topological sort for items
        List<Integer> itemOrder = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            List<Integer> order = topologicalSort(
                itemGraph, itemIndegree, n
            );

            // Check for cycle
            if (order.size() != n) {
                return new int[0];
            }

            itemOrder = order;
            break;
        }

        // Step 5: Topological sort for groups
        List<Integer> groupOrder = topologicalSort(
            groupGraph, groupIndegree, m
        );

        // Check for cycle
        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Store sorted items group-wise
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        // Put items into their respective groups
        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        // Step 7: Build final answer according to group order
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : groupItems.get(g)) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Topological Sorting using BFS
    public List<Integer> topologicalSort(
        List<List<Integer>> graph, int[] indegree, int total
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Add all nodes having indegree 0
        for (int i = 0; i < total; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Process nodes one by one
        while (!queue.isEmpty()) {

            int current = queue.poll();
            result.add(current);

            // Visit all neighbouring nodes
            for (int next : graph.get(current)) {

                indegree[next]--;

                // If no dependency is left, add to queue
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
