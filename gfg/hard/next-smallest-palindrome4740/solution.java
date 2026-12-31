import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> nextPalindrome(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();

        // 1. Check agar saare digits 9 hain
        boolean all9 = true;
        for (int x : arr) {
            if (x != 9) {
                all9 = false;
                break;
            }
        }
        if (all9) {
            ans.add(1);
            for (int i = 0; i < n - 1; i++) ans.add(0);
            ans.add(1);
            return ans;
        }

        // 2. Pehla mismatch pair dhundhein middle ke bahar
        int mid = n / 2;
        int i = mid - 1;
        int j = (n % 2 == 0) ? mid : mid + 1;

        while (i >= 0 && arr[i] == arr[j]) {
            i--;
            j++;
        }

        // Kya left half ko copy karna kaafi nahi hai?
        boolean leftSmaller = (i < 0 || arr[i] < arr[j]);

        // Left half ko right half mein mirror karein
        while (i >= 0) {
            arr[j++] = arr[i--];
        }

        // 3. Agar left chhota tha, toh middle mein 1 add karke carry propagate karein
        if (leftSmaller) {
            int carry = 1;
            i = mid - 1;
            if (n % 2 == 1) {
                arr[mid] += carry;
                carry = arr[mid] / 10;
                arr[mid] %= 10;
                j = mid + 1;
            } else {
                j = mid;
            }

            while (i >= 0) {
                arr[i] += carry;
                carry = arr[i] / 10;
                arr[i] %= 10;
                arr[j++] = arr[i--];
            }
        }

        for (int x : arr) ans.add(x);
        return ans;
    }
}
