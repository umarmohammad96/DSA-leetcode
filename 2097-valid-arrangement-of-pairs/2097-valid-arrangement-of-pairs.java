import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degreeDiff = new HashMap<>(); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            degreeDiff.put(u, degreeDiff.getOrDefault(u, 0) + 1);
            degreeDiff.put(v, degreeDiff.getOrDefault(v, 0) - 1);
        }

        // Find starting node where outDegree - inDegree == 1, if one exists
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm to avoid recursion depth issues on N = 10^5
        List<int[]> path = new ArrayList<>(pairs.length);
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> edgeStack = new ArrayDeque<>();
        nodeStack.push(start);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.removeFirst();
                nodeStack.push(next);
                edgeStack.push(curr);
                edgeStack.push(next);
            } else {
                nodeStack.pop();
                if (edgeStack.size() >= 2) {
                    int endNode = edgeStack.pop();
                    int startNode = edgeStack.pop();
                    path.add(new int[]{startNode, endNode});
                }
            }
        }

        Collections.reverse(path);
        return path.toArray(new int[pairs.length][]);
    }
}