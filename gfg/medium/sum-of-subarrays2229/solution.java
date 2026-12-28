class Solution {
    public int subarraySum(int[] arr) {
        long totalSum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            long count = (long) (i + 1) * (n - i);
            totalSum += arr[i] * count;
        }
        return (int) totalSum;
    }
}
