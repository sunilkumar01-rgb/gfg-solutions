class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        java.util.Arrays.fill(ans, -1);
        
        Stack<Integer> stack1 = new Stack<>(); // Pehla greater dhundhne ke liye
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> nums[a] - nums[b]); // Doosra greater dhundhne ke liye
        
        for (int i = 0; i < n; i++) {
            // Step 1: Check if current element is the second greater for elements in pq
            while (!pq.isEmpty() && nums[pq.peek()] < nums[i]) {
                ans[pq.poll()] = nums[i];
            }
            
            // Step 2: Check if current element is the first greater for elements in stack1
            // Agar haan, toh unhe stack1 se nikal kar pq me daalo (taaki unka doosra greater dhundh sakein)
            while (!stack1.isEmpty() && nums[stack1.peek()] < nums[i]) {
                pq.add(stack1.pop());
            }
            
            // Step 3: Current index ko stack1 me daalo
            stack1.push(i);
        }
        
        return ans;
    }
}