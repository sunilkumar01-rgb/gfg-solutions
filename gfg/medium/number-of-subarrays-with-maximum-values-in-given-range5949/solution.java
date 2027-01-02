 class Solution {
     public int countSubarrays(int[] arr, int l, int r) {
         return (int) (countAtMost(arr, r) - countAtMost(arr, l - 1));
     }

     private long countAtMost(int[] arr, int bound) {
         long count = 0;
         long len = 0;

         for (int x : arr) {
             if (x <= bound) {
                 len++;
                 count += len;
             } else {
                 len = 0;
             }
         }

         return count;
     }
 }
