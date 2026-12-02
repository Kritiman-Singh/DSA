
class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect indices
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            union(parent, rank, u, v);
        }

        // Step 3: Group characters by connected component
        Map<Integer, List<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }

        // Step 4: Sort characters in each component
        for (List<Character> chars : map.values()) {
            Collections.sort(chars, Collections.reverseOrder());
        }

        // Step 5: Build smallest string
        StringBuilder result = new StringBuilder();

        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(parent, i);

            List<Character> chars = map.get(root);

            int index = indexMap.getOrDefault(root, 0);

            result.append(chars.get(chars.size() - 1 - index));

            indexMap.put(root, index + 1);
        }

        return result.toString();
    }

    // Find with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    // Union by rank
    private void union(int[] parent, int[] rank, int x, int y) {

        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
