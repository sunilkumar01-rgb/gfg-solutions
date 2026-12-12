import java.util.TreeSet;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();
        
        for (int i = 0; i < nums.length; i++) {
            // TreeSet me wo element dhundho jo nums[i] - valueDiff se bada ya barabar ho
            Long ceiling = set.ceiling((long) nums[i] - valueDiff);
            
            // Agar aisa element mila jo nums[i] + valueDiff se chhota ya barabar hai, toh true
            if (ceiling != null && ceiling <= (long) nums[i] + valueDiff) {
                return true;
            }
            
            set.add((long) nums[i]);
            
            // Window size ko indexDiff tak maintain karo
            if (set.size() > indexDiff) {
                set.remove((long) nums[i - indexDiff]);
            }
        }
        
        return false;
    }
}