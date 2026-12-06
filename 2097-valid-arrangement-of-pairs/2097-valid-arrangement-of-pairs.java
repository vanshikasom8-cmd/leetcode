
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Store the graph using adjacency list
        Map<Integer, Stack<Integer>> graph = new HashMap<>();

        // Store in-degree and out-degree of every node
        Map<Integer, Integer> degree = new HashMap<>();

        // Build the graph
        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            // Add edge from start to end
            graph.putIfAbsent(start, new Stack<>());
            graph.get(start).push(end);

            // Calculate out-degree and in-degree
            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);
        }

        // Find the starting node
        int startNode = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                startNode = node;
                break;
            }
        }

        // Find Eulerian path using DFS
        List<Integer> path = new ArrayList<>();

        Stack<Integer> stack = new Stack<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            // If outgoing edges are available
            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                int next = graph.get(node).pop();
                stack.push(next);

            } else {

                // Add node when no outgoing edge is left
                path.add(stack.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Convert nodes into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
