class Solution {
    // Parent array for Union-Find (Disjoint Set Union)
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        // Initialize parent array for Union-Find
        parent = new int[n];

        // Create array of lists to store characters belonging to each connected component
        List<Character>[] componentCharacters = new List[n];

        // Initialize each index as its own parent and create empty list for each component
        for (int i = 0; i < n; ++i) {
            parent[i] = i;
            componentCharacters[i] = new ArrayList<>();
        }

        // Union operation: Connect all pairs in the same component
        for (List<Integer> pair : pairs) {
            int indexA = pair.get(0);
            int indexB = pair.get(1);
            // Union the two indices by connecting their roots
            parent[find(indexA)] = find(indexB);
        }

        // Convert string to character array for manipulation
        char[] charArray = s.toCharArray();

        // Group characters by their connected component
        for (int i = 0; i < n; ++i) {
            int root = find(i);
            componentCharacters[root].add(charArray[i]);
        }

        // Sort characters in each component in descending order
        // (will pop from end for ascending order result)
        for (List<Character> component : componentCharacters) {
            component.sort((a, b) -> b - a);
        }

        // Build result by taking smallest available character for each position
        for (int i = 0; i < n; ++i) {
            int root = find(i);
            List<Character> component = componentCharacters[root];
            // Remove and assign the smallest character (last element after descending sort)
            charArray[i] = component.remove(component.size() - 1);
        }

        return String.valueOf(charArray);
    }

    // Find operation with path compression for Union-Find
    private int find(int x) {
        if (parent[x] != x) {
            // Path compression: make every node point directly to root
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
