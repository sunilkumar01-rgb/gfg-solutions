import java.util.Arrays;

class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int ans = n;
        
        // Duplicates remove karo
        Arrays.sort(nums);
        int uniqueCount = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[uniqueCount++] = nums[i];
            }
        }
        
        // Sliding Window + Binary Search
        int j = 0;
        for (int i = 0; i < uniqueCount; i++) {
            while (j < uniqueCount && nums[j] < nums[i] + n) {
                j++;
            }
            ans = Math.min(ans, n - (j - i));
        }
        
        return ans;
    }
}