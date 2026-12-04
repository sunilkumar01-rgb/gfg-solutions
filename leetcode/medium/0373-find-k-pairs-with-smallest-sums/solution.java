import java.util.*;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k == 0) return ans;
        
        // Min-Heap stores: {sum, index1, index2}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        // Sirf pehle array ke min(k, length) elements push karo
        for (int i = 0; i < Math.min(k, nums1.length); i++) {
            pq.add(new int[]{nums1[i] + nums2[0], i, 0});
        }
        
        while (k-- > 0 && !pq.isEmpty()) {
            int[] curr = pq.poll();
            ans.add(Arrays.asList(nums1[curr[1]], nums2[curr[2]]));
            
            // Agar us row me aage elements hain, toh push karo
            if (curr[2] + 1 < nums2.length) {
                pq.add(new int[]{nums1[curr[1]] + nums2[curr[2] + 1], curr[1], curr[2] + 1});
            }
        }
        
        return ans;
    }
}