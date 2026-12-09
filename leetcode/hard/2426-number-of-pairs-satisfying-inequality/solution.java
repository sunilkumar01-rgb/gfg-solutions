class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums1[i] - nums2[i];
        }
        return mergeSort(arr, 0, n - 1, diff);
    }
    
    private long mergeSort(int[] arr, int left, int right, int diff) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = mergeSort(arr, left, mid, diff) + mergeSort(arr, mid + 1, right, diff);
        
        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && arr[i] > arr[j] + diff) {
                j++;
            }
            count += (right - j + 1);
        }
        
        java.util.Arrays.sort(arr, left, right + 1);
        return count;
    }
}