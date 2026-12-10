import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map me store karenge: current value -> index in nums array
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            // Pata karo ki oldVal array me kahan hai
            int index = map.get(oldVal);
            
            // Array me value update karo
            nums[index] = newVal;
            
            // Map me oldVal hatao aur newVal ka index daalo
            map.remove(oldVal);
            map.put(newVal, index);
        }
        
        return nums;
    }
}