import java.util.Arrays;

class Solution {
    public boolean makesquare(int[] matchsticks) {
        int total = 0;
        for (int m : matchsticks) total += m;
        if (total % 4 != 0) return false;
        
        int target = total / 4;
        Arrays.sort(matchsticks);
        reverse(matchsticks);
        
        int[] sides = new int[4];
        return backtrack(matchsticks, sides, 0, target);
    }
    
    private boolean backtrack(int[] nums, int[] sides, int index, int target) {
        if (index == nums.length) return true;
        
        for (int i = 0; i < 4; i++) {
            if (sides[i] + nums[index] <= target) {
                sides[i] += nums[index];
                if (backtrack(nums, sides, index + 1, target)) return true;
                sides[i] -= nums[index];
            }
            if (sides[i] == 0) break; // Optimization
        }
        return false;
    }
    
    private void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; j--;
        }
    }
}