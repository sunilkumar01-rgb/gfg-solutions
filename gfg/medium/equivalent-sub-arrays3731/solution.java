import java.util.HashMap;

class Solution {
    public int countAllDistinct(int[] arr) {
        int n = arr.length;

        // Step 1: Poore array me total distinct elements nikaalo
        HashMap<Integer, Integer> totalMap = new HashMap<>();
        for (int num : arr) {
            totalMap.put(num, 1);
        }
        int totalDistinct = totalMap.size();

        // Step 2: Sliding window se valid subarrays count karo
        HashMap<Integer, Integer> window = new HashMap<>();
        long count = 0; // Count bada ho sakta hai, isliye long use kiya
        int left = 0;

        for (int right = 0; right < n; right++) {
            window.put(arr[right], window.getOrDefault(arr[right], 0) + 1);

            // Jab window me totalDistinct ke barabar distinct elements ho jayein
            while (window.size() == totalDistinct) {
                // Is 'right' se aage ke saare subarrays valid hain
                count += (n - right);

                // Left se window ko shrink karo
                window.put(arr[left], window.get(arr[left]) - 1);
                if (window.get(arr[left]) == 0) {
                    window.remove(arr[left]);
                }
                left++;
            }
        }

        return (int) count;
    }
}