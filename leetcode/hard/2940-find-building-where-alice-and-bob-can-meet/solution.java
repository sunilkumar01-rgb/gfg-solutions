import java.util.*;

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int q = queries.length;
        int[] ans = new int[q];
        Arrays.fill(ans, -1);
        
        // Group queries by their rightmost index
        List<List<int[]>> groupedQueries = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            groupedQueries.add(new ArrayList<>());
        }
        
        for (int i = 0; i < q; i++) {
            int a = queries[i][0];
            int b = queries[i][1];
            
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            
            // Direct case: Same building or Alice can jump directly to Bob
            if (a == b || heights[a] < heights[b]) {
                ans[i] = b;
            } else {
                // Complex case: Need to find a building > b with height > max(heights[a], heights[b])
                groupedQueries.get(b).add(new int[]{Math.max(heights[a], heights[b]), i});
            }
        }
        
        // Monotonic Stack: Store indices of buildings with decreasing heights
        Stack<Integer> stack = new Stack<>();
        
        // Process from right to left
        for (int i = n - 1; i >= 0; i--) {
            // Maintain decreasing order in stack
            while (!stack.isEmpty() && heights[stack.peek()] <= heights[i]) {
                stack.pop();
            }
            
            // Answer all queries that end at index 'i'
            for (int[] query : groupedQueries.get(i)) {
                int reqHeight = query[0];
                int queryIdx = query[1];
                
                // We need the leftmost building to the right of 'i' with height > reqHeight
                // Since stack is monotonically decreasing (in terms of height), we can binary search
                
                // Find the rightmost element in the stack that satisfies the condition (which will be leftmost in index)
                int left = 0, right = stack.size() - 1;
                int bestIndex = -1;
                
                while (left <= right) {
                    int mid = left + (right - left) / 2;
                    // Since stack is top-down decreasing, bottom has largest indices, top has smallest indices
                    int stackIdx = stack.size() - 1 - mid; 
                    int buildingIdx = stack.get(stackIdx);
                    
                    if (heights[buildingIdx] > reqHeight) {
                        bestIndex = buildingIdx;
                        right = mid - 1; // Try to find a smaller index
                    } else {
                        left = mid + 1;
                    }
                }
                
                ans[queryIdx] = bestIndex;
            }
            
            // Push current building to stack
            stack.push(i);
        }
        
        return ans;
    }
}