# Numbers with Given Digit Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers  **n**  and  **sum**, determine the number of n-digit positive integers whose digits add up to sum.

- An n-digit number cannot have leading zeros; that is, the first digit must be between 1 and 9.
- If there exist no n digit number with sum of digits equal to given sum, return -1.

 **Examples :** 

```
Input: n = 2, sum = 2
Output: 2
Explanation: The valid 2-digit numbers whose digits sum to 2 are 11 and 20.
```

```
Input: n = 1, sum = 10
Output: -1
Explanation: A single-digit number can only have a digit sum between 0 and 9.
```

```
Input: n = 2, sum = 10
Output: 9
Explanation: The 2-digit numbers whose digits add up to 10 are: 19, 28, 37, 46, 55, 64, 73, 82, 91.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:07:11.587Z  

```java
class Solution {
    public int countWays(int n, int sum) {
        // Agar sum bohot chhota ya bohot bada hai (n-digit number ke liye)
        // Minimum sum n-digit number ka = 1 (jaise 100...0)
        // Maximum sum n-digit number ka = 9 * n (jaise 999...9)
        if (sum < 1 || sum > 9 * n) {
            return -1;
        }

        // dp[i][j] matlab 'i' digits use karke sum 'j' banane ke kitne tarike hain
        int[][] dp = new int[n + 1][sum + 1];

        // Base case: 0 digits se sum 0 banane ka 1 tarika hai (kuch na lo)
        dp[0][0] = 1;

        // Digits loop (1 se n tak)
        for (int i = 1; i <= n; i++) {
            // Sum loop (0 se sum tak)
            for (int j = 0; j <= sum; j++) {
                // Har possible digit 'd' (0 se 9) try karo
                for (int d = 0; d <= 9; d++) {
                    // Agar current digit, sum 'j' se chhota ya barabar hai
                    if (j >= d) {
                        dp[i][j] += dp[i - 1][j - d];
                    }
                }
            }
        }

        // dp[n][sum] me poore n digits se sum banane ke tarike honge.
        // Par hume pehle digit 0 nahi rakhna tha. 
        // Isliye direct n digits ke liye first digit 1-9 ka logic lagana hoga.

        // Ek chhota sa logic: n=1 ke liye hum direct check kar sakte hain
        // Agar n==1 aur sum<=9, toh 1 hi tarika hoga (jaise sum=5 -> '5')

        // DP approach me pehle digit ko 1-9 treat karne ke liye:
        int ans = 0;
        for (int firstDigit = 1; firstDigit <= 9; firstDigit++) {
            if (sum >= firstDigit) {
                ans += dp[n - 1][sum - firstDigit];
            }
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-of-n-digit-numbers-whose-sum-of-digits-equals-to-given-sum0733/1)