# While Loop

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, print all numbers from 0 to n in increasing order in a single line using a while loop.

 **Examples:** 

```
Input: n = 3
Output: 0 1 2 3
Explanation: Numbers from 0 to 3 in increasing order are 0 1 2 3.
``` ```
Input: n = 5
Output: 0 1 2 3 4 5
Explanation: Numbers from 0 to 5 in increasing order are 0 1 2 3 4 5.
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T18:15:20.390Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Start counting from 0
        int i = 0;

        // Loop until i reaches n (inclusive)
        while (i <= n) {
            System.out.print(i + " ");
            i++; // Increase i by 1 on each step
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/while-loop/1)