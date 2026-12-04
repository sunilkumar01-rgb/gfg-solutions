import java.util.Arrays;

class Solution {
    public int maximizeSum(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int maxSum = 0;

        // Ek visited/frequency array banao values ke liye
        // Max value 1000 (ya max element) tak
        int maxVal = arr[n - 1];
        int[] freq = new int[maxVal + 1];

        for (int num : arr) {
            freq[num]++;
        }

        // Descending order me traverse karo
        for (int i = n - 1; i >= 0; i--) {
            int num = arr[i];
            if (freq[num] > 0) {
                maxSum += num;
                freq[num]--;
                // num-1 ko bhi delete karna hai
                if (num - 1 >= 0 && freq[num - 1] > 0) {
                    freq[num - 1]--;
                }
            }
        }

        return maxSum;
    }
}