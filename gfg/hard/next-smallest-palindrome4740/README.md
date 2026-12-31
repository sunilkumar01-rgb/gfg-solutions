# Next Smallest Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a number, in the form of an array **arr[]**  containing digits from **1 to 9** (inclusive). Find the next smallest palindrome strictly larger than the given number.

 **Examples:** 

```
Input: arr[] = [9, 4, 1, 8, 7, 9, 7, 8, 3, 2, 2]
Output: [9, 4, 1, 8, 8, 0, 8, 8, 1, 4, 9]
Explanation: Next smallest palindrome is 9 4 1 8 8 0 8 8 1 4 9.

``` ```
Input: arr[] = [2, 3, 5, 4, 5]
Output: [2, 3, 6, 3, 2]
Explanation: Next smallest palindrome is 2 3 6 3 2.

```

## Solution

**Language:** Java  
**Runtime:** 1.61 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T08:45:49.362Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/next-smallest-palindrome4740/1)