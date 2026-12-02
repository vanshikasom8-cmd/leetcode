
class Solution {
    
    // Find the parent of a node
    public int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    // Join two groups
    public void union(int[] parent, int[] rank, int a, int b) {
        
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        // If both belong to the same group, do nothing
        if (rootA == rootB) {
            return;
        }

        // Join smaller tree with larger tree
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } 
        else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } 
        else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
        int n = s.length();

        // Initially, every index belongs to its own group
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices that can be swapped
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(parent, rank, a, b);
        }

        // Store characters of each group
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            
            int root = find(parent, i);

            // Create a min heap for this group if needed
            map.putIfAbsent(root, new PriorityQueue<>());

            // Add the character to the group's min heap
            map.get(root).offer(s.charAt(i));
        }

        // Build the smallest possible string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            
            int root = find(parent, i);

            // Take the smallest available character
            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
