import java.util.Arrays;

class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % k != 0) return false;
        
        int target = sum / k;
        Arrays.sort(nums);
        
        // Bade numbers pehle rakho (optimization)
        int i = 0, j = nums.length - 1;
        while (i < j) {
            int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
            i++; j--;
        }
        
        return backtrack(nums, new boolean[nums.length], 0, 0, k, target);
    }
    
    private boolean backtrack(int[] nums, boolean[] used, int start, int currentSum, int k, int target) {
        if (k == 1) return true; // Aakhri subset apne aap ban jayega
        
        if (currentSum == target) {
            return backtrack(nums, used, 0, 0, k - 1, target);
        }
        
        for (int i = start; i < nums.length; i++) {
            if (!used[i] && currentSum + nums[i] <= target) {
                used[i] = true;
                if (backtrack(nums, used, i + 1, currentSum + nums[i], k, target)) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }
}