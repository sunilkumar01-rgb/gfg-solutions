import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;

class Solution {
    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {
        int n = a.length;
        Arrays.sort(a);
        Arrays.sort(b);

        // Max-Heap storing int[]{sum, indexInA, indexInB}, sorted descending by sum
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> Integer.compare(y[0], x[0]));

        // Track visited index pairs (i, j) using a unique long key: (long) i * n + j
        HashSet<Long> visited = new HashSet<>();

        int last = n - 1;
        maxHeap.offer(new int[]{a[last] + b[last], last, last});
        visited.add((long) last * n + last);

        ArrayList<Integer> result = new ArrayList<>(k);

        while (k > 0 && !maxHeap.isEmpty()) {
            int[] curr = maxHeap.poll();
            int sum = curr[0];
            int i = curr[1];
            int j = curr[2];

            result.add(sum);
            k--;

            // Neighbor 1: (i - 1, j)
            if (i - 1 >= 0) {
                long key1 = (long) (i - 1) * n + j;
                if (!visited.contains(key1)) {
                    visited.add(key1);
                    maxHeap.offer(new int[]{a[i - 1] + b[j], i - 1, j});
                }
            }

            // Neighbor 2: (i, j - 1)
            if (j - 1 >= 0) {
                long key2 = (long) i * n + (j - 1);
                if (!visited.contains(key2)) {
                    visited.add(key2);
                    maxHeap.offer(new int[]{a[i] + b[j - 1], i, j - 1});
                }
            }
        }

        return result;
    }
}
